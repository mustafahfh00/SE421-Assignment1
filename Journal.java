public class Journal extends LibraryMaterial {

    public Journal(String libraryId, String title, String description) {
        super(libraryId, title, description);
    }

    public double getDailyFine() {
        return 3.0;
    }

    public String getType() {
        return "Journal";
    }
}