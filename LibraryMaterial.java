/*
Group Members:
1) Your Name - your.email@auis.edu.krd
2) Partner Name - partner.email@auis.edu.krd

References / Citations:
1) SE421 course syllabus: UML, flexibility, reduced duplication, design principles.
2) Java lecture notes and course material.
*/

public abstract class LibraryMaterial {
    private String libraryId;
    private String title;
    private String description;

    public LibraryMaterial(String libraryId, String title, String description) {
        this.libraryId = libraryId;
        this.title = title;
        this.description = description;
    }

    public String getLibraryId() {
        return libraryId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public abstract double getDailyFine();

    public abstract String getType();
}