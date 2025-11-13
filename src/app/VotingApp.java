package app;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Candidate;
import storage.DataStore;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class VotingApp extends Application {
    private DataStore store;
    private List<Candidate> candidates;
    private Set<String> voters;
    private Stage primaryStage;
    private final DateTimeFormatter tf = DateTimeFormatter.ofPattern("dd-MM HH:mm");

    @Override
    public void init() {
        store = new DataStore();
        candidates = new ArrayList<>(store.loadCandidates());
        voters = new HashSet<>(store.loadVoters());
    }

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        stage.setTitle("Voting System");
        stage.setScene(loginScene());
        stage.show();
    }

    private Scene loginScene() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        Label title = new Label("Online Voting");
        title.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");
        Button adminBtn = new Button("Admin");
        adminBtn.setPrefWidth(200);
        Button voterBtn = new Button("Voter");
        voterBtn.setPrefWidth(200);
        adminBtn.setOnAction(e -> primaryStage.setScene(adminAuthScene()));
        voterBtn.setOnAction(e -> primaryStage.setScene(voterIdScene()));
        root.getChildren().addAll(title, adminBtn, voterBtn);
        root.setAlignment(Pos.CENTER);
        return new Scene(root, 360, 220);
    }

    private Scene adminAuthScene() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        Label lbl = new Label("Admin Login");
        PasswordField pf = new PasswordField();
        pf.setPromptText("Password");
        Button login = new Button("Login");
        Label info = new Label();
        login.setOnAction(e -> {
            if ("admin123".equals(pf.getText())) primaryStage.setScene(adminScene());
            else info.setText("Wrong password");
        });
        Button back = new Button("Back");
        back.setOnAction(e -> primaryStage.setScene(loginScene()));
        root.getChildren().addAll(lbl, pf, login, info, back);
        root.setAlignment(Pos.CENTER_LEFT);
        return new Scene(root, 360, 220);
    }

    private Scene adminScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));
        VBox left = new VBox(8);
        left.setPrefWidth(200);

        Label h = new Label("Admin");
        h.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");
        TextField nameField = new TextField();
        nameField.setPromptText("Candidate name");
        Button add = new Button("Add candidate");
        add.setOnAction(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) return;
            int id = nextId();
            Candidate c = new Candidate(id, name, 0);
            candidates.add(c);
            store.saveCandidates(candidates);
            nameField.clear();
            left.getChildren().setAll(h, nameField, add);
            populateCandidatesVBox(left);
        });

        Button reset = new Button("Reset votes");
        reset.setOnAction(e -> {
            for (Candidate c : candidates) {
                try {
                    java.lang.reflect.Field f = Candidate.class.getDeclaredField("votes");
                    f.setAccessible(true);
                    f.setInt(c, 0);
                } catch (Exception ignored) {}
            }
            store.saveCandidates(candidates);
            store.clearVoters();
            voters.clear();
            populateCandidatesVBox(left);
            showAlert("Reset", "Votes and voter list cleared");
        });

        Button back = new Button("Back");
        back.setOnAction(e -> primaryStage.setScene(loginScene()));

        left.getChildren().addAll(h, nameField, add, reset, back);
        populateCandidatesVBox(left);

        VBox center = new VBox(8);
        center.setPadding(new Insets(6));
        Label res = new Label("Results");
        res.setStyle("-fx-font-size:14px; -fx-font-weight:bold;");
        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        refreshResults(resultArea);
        Button refresh = new Button("Refresh");
        refresh.setOnAction(ev -> refreshResults(resultArea));
        center.getChildren().addAll(res, resultArea, refresh);

        root.setLeft(left);
        root.setCenter(center);
        return new Scene(root, 640, 380);
    }

    private void populateCandidatesVBox(VBox box) {
        List<javafx.scene.Node> nodes = new ArrayList<>(box.getChildren().subList(0, Math.min(5, box.getChildren().size())));
        for (Candidate c : candidates) {
            Label lbl = new Label(c.getId() + ". " + c.getName() + " (" + c.getVotes() + " votes)");
            nodes.add(lbl);
        }
        box.getChildren().setAll(nodes);
    }

    private void refreshResults(TextArea area) {
        StringBuilder sb = new StringBuilder();
        for (Candidate c : candidates) sb.append(c.getId()).append(". ").append(c.getName()).append(" -> ").append(c.getVotes()).append(" votes\n");
        area.setText(sb.toString());
    }

    private Scene voterIdScene() {
        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        Label label = new Label("Voter ID");
        TextField idField = new TextField();
        idField.setPromptText("Enter unique voter id");
        Button proceed = new Button("Proceed");
        Label info = new Label();
        proceed.setOnAction(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) { info.setText("Enter id"); return; }
            if (voters.contains(id)) { info.setText("You have already voted"); return; }
            primaryStage.setScene(voterScene(id));
        });
        Button back = new Button("Back");
        back.setOnAction(e -> primaryStage.setScene(loginScene()));
        root.getChildren().addAll(label, idField, proceed, info, back);
        return new Scene(root, 360, 220);
    }

    private Scene voterScene(String voterId) {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(12));
        Label title = new Label("Vote Now");
        title.setStyle("-fx-font-size:16px; -fx-font-weight:bold;");
        VBox list = new VBox(8);
        for (Candidate c : candidates) {
            HBox row = new HBox(10);
            Label name = new Label(c.getId() + ". " + c.getName());
            Button vote = new Button("Vote");
            vote.setOnAction(e -> {
                c.addVote();
                store.saveCandidates(candidates);
                store.appendVoter(voterId);
                voters.add(voterId);
                showAlert("Thanks", "Your vote for " + c.getName() + " is recorded at " + LocalDateTime.now().format(tf));
                primaryStage.setScene(loginScene());
            });
            row.getChildren().addAll(name, vote);
            row.setAlignment(Pos.CENTER_LEFT);
            list.getChildren().add(row);
        }
        ScrollPane sp = new ScrollPane(list);
        sp.setFitToWidth(true);
        Button back = new Button("Back");
        back.setOnAction(e -> primaryStage.setScene(loginScene()));
        VBox top = new VBox(6, title);
        root.setTop(top);
        root.setCenter(sp);
        root.setBottom(back);
        BorderPane.setAlignment(back, Pos.CENTER);
        return new Scene(root, 520, 380);
    }

    private int nextId() {
        if (candidates.isEmpty()) return 1;
        return candidates.get(candidates.size() - 1).getId() + 1;
    }

    private void showAlert(String title, String text) {
        Platform.runLater(() -> {
            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setTitle(title);
            a.setHeaderText(null);
            a.setContentText(text);
            a.showAndWait();
        });
    }

    @Override
    public void stop() {
        store.saveCandidates(candidates);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
