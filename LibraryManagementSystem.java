
import java.util.ArrayList;
import java.util.Scanner;

class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<Book>();

        Student student = new Student(101, "Anuja");

        books.add(new Book(1, "Java Programming", "James Gosling"));
        books.add(new Book(2, "Python Basics", "Guido van Rossum"));

        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. View All Books");
            System.out.println("2. Add Book");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Student Details");
            System.out.println("7. Exit");
            System.out.println("8. Demonstrate Polymorphism");

            choice = readInt(sc, "Enter your choice: ");

            boolean found = false;

            switch (choice) {

                case 1:
                    for (Book b : books) {
                        b.displayDetails();
                        System.out.println("----------------");
                    }
                    break;

                case 2:
                    int id = readInt(sc, "Enter Book ID: ");

                    boolean duplicate = false;

                    for (Book b : books) {
                        if (b.itemId == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Book ID Already Exists!");
                    } else {

                        System.out.print("Enter Book Name: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        books.add(new Book(id, title, author));
                        System.out.println("Book Added Successfully!");
                    }
                    break;

                case 3:
                    int searchId = readInt(sc, "Enter Book ID to Search: ");

                    for (Book b : books) {
                        if (b.itemId == searchId) {
                            b.displayDetails();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 4:
                    int issueId = readInt(sc, "Enter Book ID to Issue: ");

                    for (Book b : books) {
                        if (b.itemId == issueId) {
                            found = true;

                            if (b.isAvailable()) {
                                b.setAvailable(false);
                                System.out.println("Book Issued Successfully!");
                            } else {
                                System.out.println("Book Already Issued!");
                            }
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 5:
                    int returnId = readInt(sc, "Enter Book ID to Return: ");

                    for (Book b : books) {
                        if (b.itemId == returnId) {
                            found = true;

                            if (!b.isAvailable()) {
                                b.setAvailable(true);
                                System.out.println("Book Returned Successfully!");
                            } else {
                                System.out.println("Book Was Not Issued!");
                            }
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book Not Found!");
                    }
                    break;

                case 6:
                    student.displayRole();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                case 8:
                    PolymorphismDemo.displayItems();
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine();

            try {
                return Integer.parseInt(input);
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid Input! Please Enter Numbers Only.");
            }
        }
    }
}
