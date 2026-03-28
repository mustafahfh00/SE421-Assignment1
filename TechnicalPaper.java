public class TechnicalPaper extends LibraryMaterial {

    public TechnicalPaper(String libraryId, String title, String description) {
        super(libraryId, title, description);
    }

    public double getDailyFine() {
        return 2.0;
    }

    public String getType() {
        return "Technical Paper";
    }
}