public class Borrower {
    private String auisId;
    private String name;

    public Borrower(String auisId, String name) {
        this.auisId = auisId;
        this.name = name;
    }

    public String getAuisId() {
        return auisId;
    }

    public String getName() {
        return name;
    }
}