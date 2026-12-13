
class Book extends LibraryItem {
    private String author;
    private boolean available;

    Book(int itemId, String title, String author) {
        super(itemId, title);
        this.author = author;
        this.available = true;
    }

    @Override
    void displayDetails() {
        System.out.println("Book ID: " + itemId);
        System.out.println("Book Name: " + title);
        System.out.println("Author: " + author);
        System.out.println("Available: " + available);
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
