import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Example of planning what to read next.
 */
public final class ReadingListDemo {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private ReadingListDemo() {
    }

    /**
     * Demonstrates organizing a personal reading list.
     *
     * @param args
     *            command-line arguments
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        BookList list = new BookList1L();

        list.addBook(0, "Dune");
        list.addBook(1, "Emma");
        list.addBook(2, "Jane Eyre");

        if (list.contains("Jane Eyre")) {
            list.moveBook(2, 0);
            list.setStatus("Jane Eyre", BookList.ReadingStatus.READING);
        }
        list.removeBook(1);

        out.println("Currently reading:");
        for (int i = 0; i < list.length(); i++) {
            if (list.statusAt(i) == BookList.ReadingStatus.READING) {
                out.println(list.bookAt(i));
            }
        }
        out.println("Want to read:");
        for (int i = 0; i < list.length(); i++) {
            if (list.statusAt(i) == BookList.ReadingStatus.WANT_TO_READ) {
                out.println(list.bookAt(i));
            }
        }
        out.close();
    }
}
