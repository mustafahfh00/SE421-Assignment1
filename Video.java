public class Video extends LibraryMaterial {

    public Video(String libraryId, String title, String description) {
        super(libraryId, title, description);
    }

    public double getDailyFine() {
        return 1.0;
    }

    public String getType() {
        return "Video";
    }
}