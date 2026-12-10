import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Tests for the BookList secondary methods.
 */
public class BookListTest {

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
    public void testContainsEmpty() {
        BookList list = new BookList1L();
        assertFalse(list.contains("Emma"));
        assertEquals(0, list.length());
    }

    @Test
    public void testContainsPresent() {
        BookList list = this.sample();
        assertTrue(list.contains("Emma"));
        assertTrue(list.contains("Jane Eyre"));
        this.checkSample(list);
    }

    @Test
    public void testContainsMissing() {
        BookList list = this.sample();
        assertFalse(list.contains("Dune"));
        assertFalse(list.contains("emma"));
        this.checkSample(list);
    }

    @Test
    public void testMoveBookForward() {
        BookList list = this.sample();
        list.addBook(2, "Dune");
        list.moveBook(0, 2);
        assertEquals(3, list.length());
        this.checkBook(list, 0, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
        this.checkBook(list, 1, "Dune", BookList.ReadingStatus.WANT_TO_READ,
                "");
        this.checkBook(list, 2, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
    }

    @Test
    public void testMoveBookBackward() {
        BookList list = this.sample();
        list.moveBook(1, 0);
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
        this.checkBook(list, 1, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
    }

    @Test
    public void testMoveBookSamePosition() {
        BookList list = this.sample();
        list.moveBook(0, 0);
        this.checkSample(list);
    }

    @Test
    public void testSetStatus() {
        BookList list = this.sample();
        list.setStatus("Jane Eyre", BookList.ReadingStatus.COMPLETED);
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.COMPLETED,
                "");
    }

    @Test
    public void testGetStatus() {
        BookList list = this.sample();
        assertEquals(BookList.ReadingStatus.READING,
                list.getStatus("Jane Eyre"));
        this.checkSample(list);
    }

    @Test
    public void testWriteReviewNew() {
        BookList list = this.sample();
        list.writeReview("Jane Eyre", "Great characters");
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "Great characters");
    }

    @Test
    public void testWriteReviewReplace() {
        BookList list = this.sample();
        list.writeReview("Emma", "Funny");
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Funny");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testWriteReviewClear() {
        BookList list = this.sample();
        list.writeReview("Emma", "");
        assertEquals(2, list.length());
        this.checkBook(list, 0, "Emma", BookList.ReadingStatus.COMPLETED, "");
        this.checkBook(list, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testGetReview() {
        BookList list = this.sample();
        assertEquals("Good", list.getReview("Emma"));
        assertEquals("", list.getReview("Jane Eyre"));
        this.checkSample(list);
    }

    @Test
    public void testToStringEmpty() {
        BookList list = new BookList1L();
        assertEquals("[]", list.toString());
        assertEquals(0, list.length());
    }

    @Test
    public void testToStringNonempty() {
        BookList list = this.sample();
        assertEquals("[Emma (COMPLETED): Good, Jane Eyre (READING): ]",
                list.toString());
        this.checkSample(list);
    }

    @Test
    public void testEqualsEmpty() {
        BookList first = new BookList1L();
        BookList second = new BookList1L();
        assertTrue(first.equals(second));
        assertEquals(0, first.length());
        assertEquals(0, second.length());
    }

    @Test
    public void testEqualsSame() {
        BookList first = this.sample();
        BookList second = this.sample();
        assertTrue(first.equals(first));
        assertTrue(first.equals(second));
        assertTrue(second.equals(first));
        this.checkSample(first);
        this.checkSample(second);
    }

    @Test
    public void testEqualsDifferentLength() {
        BookList first = this.sample();
        BookList second = new BookList1L();
        assertFalse(first.equals(second));
        this.checkSample(first);
        assertEquals(0, second.length());
    }

    @Test
    public void testEqualsDifferentTitle() {
        BookList first = this.sample();
        BookList second = this.sample();
        second.removeBook(1);
        second.addBook(1, "Dune");
        second.setStatusAt(1, BookList.ReadingStatus.READING);
        assertFalse(first.equals(second));
        this.checkSample(first);
        assertEquals(2, second.length());
        this.checkBook(second, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(second, 1, "Dune", BookList.ReadingStatus.READING, "");
    }

    @Test
    public void testEqualsDifferentOrder() {
        BookList first = this.sample();
        BookList second = this.sample();
        second.moveBook(1, 0);
        assertFalse(first.equals(second));
        this.checkSample(first);
        assertEquals(2, second.length());
        this.checkBook(second, 0, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
        this.checkBook(second, 1, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
    }

    @Test
    public void testEqualsDifferentStatus() {
        BookList first = this.sample();
        BookList second = this.sample();
        second.setStatusAt(1, BookList.ReadingStatus.COMPLETED);
        assertFalse(first.equals(second));
        this.checkSample(first);
        assertEquals(2, second.length());
        this.checkBook(second, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Good");
        this.checkBook(second, 1, "Jane Eyre", BookList.ReadingStatus.COMPLETED,
                "");
    }

    @Test
    public void testEqualsDifferentReview() {
        BookList first = this.sample();
        BookList second = this.sample();
        second.setReviewAt(0, "Different");
        assertFalse(first.equals(second));
        this.checkSample(first);
        assertEquals(2, second.length());
        this.checkBook(second, 0, "Emma", BookList.ReadingStatus.COMPLETED,
                "Different");
        this.checkBook(second, 1, "Jane Eyre", BookList.ReadingStatus.READING,
                "");
    }

    @Test
    public void testEqualsOtherObject() {
        BookList list = this.sample();
        assertFalse(list.equals("Emma"));
        assertFalse(list.equals(null));
        this.checkSample(list);
    }

    @Test
    public void testHashCodeEqualLists() {
        BookList first = this.sample();
        BookList second = this.sample();
        assertEquals(first.hashCode(), second.hashCode());
        this.checkSample(first);
        this.checkSample(second);
    }

    @Test
    public void testHashCodeEmpty() {
        BookList first = new BookList1L();
        BookList second = new BookList1L();
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals(0, first.length());
        assertEquals(0, second.length());
    }
}
