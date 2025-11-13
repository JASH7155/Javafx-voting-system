package model;

public class Candidate {
    private int id;
    private String name;
    private int votes;

    public Candidate(int id, String name, int votes) {
        this.id = id;
        this.name = name;
        this.votes = votes;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getVotes() { return votes; }
    public void addVote() { votes++; }
    public String toLine() { return id + "|" + name + "|" + votes; }
    public static Candidate fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length < 3) return null;
        try {
            int id = Integer.parseInt(p[0]);
            String name = p[1];
            int votes = Integer.parseInt(p[2]);
            return new Candidate(id, name, votes);
        } catch (Exception e) {
            return null;
        }
    }
}
