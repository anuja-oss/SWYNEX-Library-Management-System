
class PolymorphismDemo {
    public static void displayItems() {

        LibraryItem item1 = new Book(
            10, "Java Programming", "James Gosling"
        );

        LibraryItem item2 = new Magazine(
            20, "Science Today", "ABC Publications"
        );

        System.out.println("\n===== RUNTIME POLYMORPHISM =====");

        item1.displayDetails();

        System.out.println("----------------");

        item2.displayDetails();
    }
}
