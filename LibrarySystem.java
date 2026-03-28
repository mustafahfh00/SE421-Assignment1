public class LibrarySystem {
    private LibraryMaterial[] materials;
    private Borrower[] borrowers;
    private LendRecord[] lendRecords;

    private int materialCount;
    private int borrowerCount;
    private int lendRecordCount;

    public LibrarySystem() {
        materials = new LibraryMaterial[100];
        borrowers = new Borrower[100];
        lendRecords = new LendRecord[500];

        materialCount = 0;
        borrowerCount = 0;
        lendRecordCount = 0;
    }

    public void addMaterial(LibraryMaterial material) {
        materials[materialCount] = material;
        materialCount++;
    }

    public void addBorrower(Borrower borrower) {
        borrowers[borrowerCount] = borrower;
        borrowerCount++;
    }

    public LibraryMaterial findMaterialById(String libraryId) {
        for (int i = 0; i < materialCount; i++) {
            if (materials[i].getLibraryId().equals(libraryId)) {
                return materials[i];
            }
        }
        return null;
    }

    public Borrower findBorrowerById(String auisId) {
        for (int i = 0; i < borrowerCount; i++) {
            if (borrowers[i].getAuisId().equals(auisId)) {
                return borrowers[i];
            }
        }
        return null;
    }

    public boolean isMaterialAlreadyLent(String libraryId) {
        for (int i = 0; i < lendRecordCount; i++) {
            if (lendRecords[i].getMaterial().getLibraryId().equals(libraryId)
                    && !lendRecords[i].isReturned()) {
                return true;
            }
        }
        return false;
    }

    public int countActiveLendsForBorrower(String auisId) {
        int count = 0;

        for (int i = 0; i < lendRecordCount; i++) {
            if (lendRecords[i].getBorrower().getAuisId().equals(auisId)
                    && !lendRecords[i].isReturned()) {
                count++;
            }
        }

        return count;
    }

    public boolean lendItem(String auisId, String libraryId, int currentDay) {
        Borrower borrower = findBorrowerById(auisId);
        LibraryMaterial material = findMaterialById(libraryId);

        if (borrower == null || material == null) {
            return false;
        }

        if (isMaterialAlreadyLent(libraryId)) {
            return false;
        }

        if (countActiveLendsForBorrower(auisId) >= 5) {
            return false;
        }

        lendRecords[lendRecordCount] = new LendRecord(borrower, material, currentDay);
        lendRecordCount++;

        return true;
    }

    public double returnItem(String libraryId, int currentDay) {
        for (int i = 0; i < lendRecordCount; i++) {
            if (lendRecords[i].getMaterial().getLibraryId().equals(libraryId)
                    && !lendRecords[i].isReturned()) {

                lendRecords[i].returnItem(currentDay);
                return lendRecords[i].calculateFine(currentDay);
            }
        }

        return -1.0;
    }

    public void printAllLentItemsTable(int currentDay) {
        System.out.println();
        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-20s %-15s %-10s %-10s %-10s%n",
                "Lib ID", "AUIS ID", "Title", "Type", "Due Day", "Returned", "Fine");
        System.out.println("--------------------------------------------------------------------------------------------");

        for (int i = 0; i < lendRecordCount; i++) {
            LendRecord record = lendRecords[i];
            System.out.printf("%-10s %-10s %-20s %-15s %-10d %-10s $%-10.2f%n",
                    record.getMaterial().getLibraryId(),
                    record.getBorrower().getAuisId(),
                    record.getMaterial().getTitle(),
                    record.getMaterial().getType(),
                    record.getDueDay(),
                    record.isReturned() ? "Yes" : "No",
                    record.calculateFine(currentDay));
        }

        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.println();
    }
}