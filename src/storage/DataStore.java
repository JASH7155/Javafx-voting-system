package storage;

import model.Candidate;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class DataStore {
    private final Path dataDir = Paths.get("data");
    private final Path candidatesFile = dataDir.resolve("candidates.txt");
    private final Path votedFile = dataDir.resolve("users_voted.txt");

    public DataStore() {
        try { if (!Files.exists(dataDir)) Files.createDirectories(dataDir); }
        catch (IOException ignored) {}
    }

    public List<Candidate> loadCandidates() {
        try {
            if (!Files.exists(candidatesFile)) {
                List<String> def = Arrays.asList("1|Alice|0","2|Bob|0");
                Files.write(candidatesFile, def, StandardOpenOption.CREATE);
            }
            List<String> lines = Files.readAllLines(candidatesFile);
            List<Candidate> list = new ArrayList<>();
            for (String l : lines) {
                Candidate c = Candidate.fromLine(l);
                if (c != null) list.add(c);
            }
            return list;
        } catch (IOException e) { return new ArrayList<>(); }
    }

    public void saveCandidates(List<Candidate> candidates) {
        try {
            List<String> lines = new ArrayList<>();
            for (Candidate c : candidates) lines.add(c.toLine());
            Files.write(candidatesFile, lines, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException ignored) {}
    }

    public Set<String> loadVoters() {
        try {
            if (!Files.exists(votedFile)) Files.createFile(votedFile);
            List<String> lines = Files.readAllLines(votedFile);
            Set<String> s = new HashSet<>();
            for (String l : lines) if (!l.trim().isEmpty()) s.add(l.trim());
            return s;
        } catch (IOException e) { return new HashSet<>(); }
    }

    public void appendVoter(String voterId) {
        try { Files.write(votedFile, Arrays.asList(voterId), StandardOpenOption.CREATE, StandardOpenOption.APPEND); }
        catch (IOException ignored) {}
    }

    public void clearVoters() {
        try { Files.write(votedFile, new ArrayList<>(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING); }
        catch (IOException ignored) {}
    }
}
