public class LendRecord {
    private Borrower borrower;
    private LibraryMaterial material;
    private int borrowDay;
    private int dueDay;
    private int returnDay;
    private boolean returned;

    public LendRecord(Borrower borrower, LibraryMaterial material, int borrowDay) {
        this.borrower = borrower;
        this.material = material;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + 14;
        this.returnDay = -1;
        this.returned = false;
    }

    public Borrower getBorrower() {
        return borrower;
    }

    public LibraryMaterial getMaterial() {
        return material;
    }

    public int getBorrowDay() {
        return borrowDay;
    }

    public int getDueDay() {
        return dueDay;
    }

    public int getReturnDay() {
        return returnDay;
    }

    public boolean isReturned() {
        return returned;
    }

    public void returnItem(int day) {
        this.returnDay = day;
        this.returned = true;
    }

    public double calculateFine(int currentDay) {
        int effectiveDay;

        if (returned) {
            effectiveDay = returnDay;
        } else {
            effectiveDay = currentDay;
        }

        if (effectiveDay <= dueDay) {
            return 0.0;
        }

        int lateDays = effectiveDay - dueDay;
        return lateDays * material.getDailyFine();
    }
}