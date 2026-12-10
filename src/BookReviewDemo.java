import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Example of keeping reviews for a book club.
 */
public final class BookReviewDemo {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private BookReviewDemo() {
    }

    /**
     * Demonstrates writing reviews and creating a completed-books report.
     *
     * @param args
     *            command-line arguments
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();
        BookList club = new BookList1L();

        club.addBook(0, "Emma");
        club.addBook(1, "Dune");
        club.addBook(2, "Jane Eyre");

        club.setStatus("Emma", BookList.ReadingStatus.COMPLETED);
        club.writeReview("Emma", "Funny characters and a good ending.");
        club.setStatus("Dune", BookList.ReadingStatus.COMPLETED);
        club.writeReview("Dune", "Interesting world and story.");
        club.setStatus("Jane Eyre", BookList.ReadingStatus.READING);

        out.println("Book club reviews:");
        for (int i = 0; i < club.length(); i++) {
            String title = club.bookAt(i);
            if (club.getStatus(title) == BookList.ReadingStatus.COMPLETED) {
                out.println(title + ": " + club.getReview(title));
            }
        }
        out.close();
    }
}
