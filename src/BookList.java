package components.booklist;

/**
 * BookList enhanced component.
 */
public interface BookList extends BookListKernel {

    /**
     * Checks whether a book is in the list.
     *
     * @param title
     *            title to search for
     * @return true if the title is found, false otherwise
     * @requires title is not null
     * @ensures contains = true if and only if a book in this has the given
     *          title
     */
    boolean contains(String title);

    /**
     * Moves a book to a different position in the list.
     *
     * @param from
     *            original position of the book
     * @param to
     *            final position of the book
     * @updates this
     * @requires 0 &lt;= from &lt; length of this and 0 &lt;= to &lt; length of
     *           this
     * @ensures this is #this with the book at from moved to position to. The
     *          book keeps its status and review, and all other books stay in
     *          the same relative order.
     */
    void moveBook(int from, int to);

    /**
     * Changes the status of a book.
     *
     * @param title
     *            title of the book
     * @param status
     *            new reading status
     * @updates this
     * @requires a book with the given title is in this and status is not null
     * @ensures this is #this with the status of the book with the given title
     *          changed to status
     */
    void setStatus(String title, ReadingStatus status);

    /**
     * Reports the status of a book.
     *
     * @param title
     *            title of the book
     * @return reading status of the book
     * @requires a book with the given title is in this
     * @ensures getStatus is the status of the book with the given title
     */
    ReadingStatus getStatus(String title);

    /**
     * Writes or changes a book review.
     *
     * @param title
     *            title of the book
     * @param review
     *            new review (empty string to remove the review)
     * @updates this
     * @requires a book with the given title is in this and review is not null
     * @ensures this is #this with the review of the book with the given title
     *          changed to review
     */
    void writeReview(String title, String review);

    /**
     * Reports the review of a book.
     *
     * @param title
     *            title of the book
     * @return review of the book, or an empty string if there is no review
     * @requires a book with the given title is in this
     * @ensures getReview is the review of the book with the given title
     */
    String getReview(String title);
}
