import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Tests for the BookList kernel and Standard methods.
 */
public class BookList1LTest {

    /**
     * Creates a two-book list for testing.
     *
     * @return test book list
     */
    private BookList sample() {
        BookList list = new BookList1L();
        list.addBook(0, "Emma");
        list.addBook(1, "Jane Eyre");
        list.setStatusAt(0, BookList.ReadingStatus.COMPLETED);
        list.setReviewAt(0, "Good");
        list.setStatusAt(1, BookList.ReadingStatus.READING);
        return list;
    }

    /**
     * Checks the title, status, and review at a position.
     *
     * @param list
     *            list to check
     * @param position
     *            position of the book
     * @param title
     *            expected title
     * @param status
     *            expected status
     * @param review
     *            expected review
     * @requires 0 &lt;= position &lt; length of list
     * @ensures the book at position has the expected values
     */
    private void checkBook(BookList list, int position, String title,
            BookList.ReadingStatus status, String review) {
        assertEquals(title, list.bookAt(position));
        assertEquals(status, list.statusAt(position));
        assertEquals(review, list.reviewAt(position));
    }

    /**
     * Checks that a list still has the original test values.
     *
     * @param list
     *            list to check
     */
    private void checkSample(BookList list) {
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testConstructor() {
        BookList list = new BookList1L();
        assertEquals(0, list.length());
    }

    @Test
    public void testNewInstance() {
        BookList list = this.sample();
        BookList other = list.newInstance();
        assertEquals(list.getClass(), other.getClass());
        assertEquals(0, other.length());
        other.addBook(0, "Dune");
        this.checkSample(list);
        assertEquals("Dune", other.bookAt(0));
    }

    @Test
    public void testClearEmpty() {
        BookList list = new BookList1L();
        list.clear();
        assertEquals(0, list.length());
    }

    @Test
    public void testClearNonempty() {
        BookList list = this.sample();
        list.clear();
        assertEquals(0, list.length());
        list.addBook(0, "Dune");
        this.checkBook(list, 0, "Dune", BookList.ReadingStatus.WANT_TO_READ,
                "");
    }

    @Test
    public void testTransferFromNonempty() {
        BookList source = this.sample();
        BookList target = new BookList1L();
        target.addBook(0, "Dune");
        target.transferFrom(source);
        this.checkSample(target);
        assertEquals(0, source.length());
        source.addBook(0, "Dune");
        this.checkSample(target);
    }

    @Test
    public void testTransferFromEmpty() {
        BookList source = new BookList1L();
        BookList target = this.sample();
        target.transferFrom(source);
        assertEquals(0, target.length());
        assertEquals(0, source.length());
    }

    @Test
    public void testAddBookEmpty() {
        BookList list = new BookList1L();
        list.addBook(0, "Dune");
        assertEquals(1, list.length());
        this.checkBook(list, 0, "Dune", BookList.ReadingStatus.WANT_TO_READ,
                "");
    }

    @Test
    public void testAddBookFront() {
        BookList list = this.sample();
        list.addBook(0, "Dune");
        assertEquals(3, list.length());
        this.checkBook(list, 0, "Dune", BookList.ReadingStatus.WANT_TO_READ,
                "");
        this.checkBook(list, 1, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 2, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testAddBookMiddle() {
        BookList list = this.sample();
        list.addBook(1, "Dune");
        assertEquals(3, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Dune", BookList.ReadingStatus.WANT_TO_READ,
                "");
        this.checkBook(list, 2, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testAddBookEnd() {
        BookList list = this.sample();
        list.addBook(2, "Dune");
        assertEquals(3, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
        this.checkBook(list, 2, "Dune", BookList.ReadingStatus.WANT_TO_READ,
                "");
    }

    @Test
    public void testRemoveBookOnly() {
        BookList list = new BookList1L();
        list.addBook(0, "Dune");
        assertEquals("Dune", list.removeBook(0));
        assertEquals(0, list.length());
    }

    @Test
    public void testRemoveBookFront() {
        BookList list = this.sample();
        assertEquals("Emma", list.removeBook(0));
        assertEquals(1, list.length());
        this.checkBook(list, 0, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testRemoveBookMiddle() {
        BookList list = this.sample();
        list.addBook(1, "Dune");
        assertEquals("Dune", list.removeBook(1));
        this.checkSample(list);
    }

    @Test
    public void testRemoveBookEnd() {
        BookList list = this.sample();
        assertEquals("Jane Eyre", list.removeBook(1));
        assertEquals(1, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
    }

    @Test
    public void testBookAt() {
        BookList list = this.sample();
        assertEquals("Jane Eyre", list.bookAt(1));
        this.checkSample(list);
    }

    @Test
    public void testLengthNonempty() {
        BookList list = this.sample();
        assertEquals(2, list.length());
        this.checkSample(list);
    }

    @Test
    public void testStatusAt() {
        BookList list = this.sample();
        assertEquals(BookList.ReadingStatus.COMPLETED, list.statusAt(0));
        this.checkSample(list);
    }

    @Test
    public void testSetStatusAt() {
        BookList list = this.sample();
        list.setStatusAt(1, BookList.ReadingStatus.COMPLETED);
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.COMPLETED,
                "");
    }

    @Test
    public void testReviewAt() {
        BookList list = this.sample();
        assertEquals("Good", list.reviewAt(0));
        assertEquals("", list.reviewAt(1));
        this.checkSample(list);
    }

    @Test
    public void testSetReviewAt() {
        BookList list = this.sample();
        list.setReviewAt(1, "Interesting");
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "Interesting");
    }

    @Test
    public void testClearReview() {
        BookList list = this.sample();
        list.setReviewAt(0, "");
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED, "");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }
}
