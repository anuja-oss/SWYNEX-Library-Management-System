
abstract class LibraryItem {
    protected int itemId;
    protected String title;

    LibraryItem(int itemId, String title) {
        this.itemId = itemId;
        this.title = title;
    }

    abstract void displayDetails();
}
