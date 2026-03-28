public class Book extends LibraryMaterial {

    public Book(String libraryId, String title, String description) {
        super(libraryId, title, description);
    }

    public double getDailyFine() {
        return 3.0;
    }

    public String getType() {
        return "Book";
    }
}