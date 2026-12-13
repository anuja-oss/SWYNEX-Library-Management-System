
class Magazine extends LibraryItem {
    private String publisher;

    Magazine(int itemId, String title, String publisher) {
        super(itemId, title);
        this.publisher = publisher;
    }

    @Override
    void displayDetails() {
        System.out.println("Magazine ID: " + itemId);
        System.out.println("Magazine Name: " + title);
        System.out.println("Publisher: " + publisher);
    }
}
