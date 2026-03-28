import java.util.Scanner;

/*
Group Members:
1) Mustafa Haitham - mh22197@auis.edu.krd
2) Hazeen - partner.email@auis.edu.krd

*/

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibrarySystem system = new LibrarySystem();

        int currentDay = 1;
        int choice;

        preloadData(system);

        do {
            printMenu();
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter AUIS ID: ");
                String auisId = scanner.nextLine();

                System.out.print("Enter Library ID: ");
                String libraryId = scanner.nextLine();

                boolean success = system.lendItem(auisId, libraryId, currentDay);

                if (success) {
                    System.out.println("Item lent successfully. Due day: " + (currentDay + 14));
                } else {
                    System.out.println("Lending failed. Check borrower/item, limit, or availability.");
                }

                system.printAllLentItemsTable(currentDay);

            } else if (choice == 2) {
                System.out.print("Enter Library ID to return: ");
                String libraryId = scanner.nextLine();

                double fine = system.returnItem(libraryId, currentDay);

                if (fine >= 0) {
                    System.out.println("Item returned successfully.");
                    System.out.println("Total fine: $" + fine);
                } else {
                    System.out.println("Return failed. Item not found or already returned.");
                }

                system.printAllLentItemsTable(currentDay);

            } else if (choice == 3) {
                system.printAllLentItemsTable(currentDay);

            } else if (choice == 4) {
                currentDay++;
                System.out.println("Moved to next day. Current day = " + currentDay);

            } else if (choice == 5) {
                System.out.println("Exiting application...");
            } else {
                System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }

    public static void printMenu() {
        System.out.println("========== AUIS Library Office ==========");
        System.out.println("1. Lend item");
        System.out.println("2. Return item");
        System.out.println("3. Show lent items table");
        System.out.println("4. Move to next day");
        System.out.println("5. Exit");
        System.out.print("Choose: ");
    }

    public static void preloadData(LibrarySystem system) {
        system.addMaterial(new Book("B101", "Clean Code", "Software craftsmanship book"));
        system.addMaterial(new Video("V201", "Java Basics", "Educational video"));
        system.addMaterial(new Journal("J301", "AI Journal", "Artificial Intelligence research"));
        system.addMaterial(new TechnicalPaper("T401", "Distributed Systems", "Technical research paper"));

        system.addBorrower(new Borrower("AUIS001", "Ali"));
        system.addBorrower(new Borrower("AUIS002", "Sara"));
        system.addBorrower(new Borrower("AUIS003", "Omar"));
    }
}