package components.booklist;

import components.standard.Standard;

/**
 * BookList kernel component.
 *
 * @mathmodel type BookListKernel is modeled by a sequence of books. Each book
 *            has a unique nonempty title, a reading status, and a review. The
 *            review may be an empty string. Titles are case-sensitive.
 * @initially <pre>
 * (no argument):
 *  ensures this is empty
 * </pre>
 */
public interface BookListKernel extends Standard<BookList> {

    /**
     * The reading status of a book.
     */
    enum ReadingStatus {
        WANT_TO_READ, READING, COMPLETED
    }

    /**
     * Adds a new book at the given position.
     *
     * @param position
     *            position to add the book
     * @param title
     *            title of the book
     * @updates this
     * @requires 0 &lt;= position &lt;= length of this and title is neither null
     *           nor empty and is not already in this
     * @ensures this is #this with a book inserted at position with the given
     *          title, WANT_TO_READ status, and an empty review
     */
    void addBook(int position, String title);

    /**
     * Removes a book and returns its title.
     *
     * @param position
     *            position of the book to remove
     * @return title of the removed book
     * @updates this
     * @requires 0 &lt;= position &lt; length of this
     * @ensures removeBook is the title of the book at position in #this and
     *          this is #this with that book removed
     */
    String removeBook(int position);

    /**
     * Reports the title at the given position.
     *
     * @param position
     *            position of the book
     * @return title at position
     * @requires 0 &lt;= position &lt; length of this
     * @ensures bookAt is the title of the book at position in this
     */
    String bookAt(int position);

    /**
     * Reports the number of books in the list.
     *
     * @return number of books
     * @ensures length is the number of books in this
     */
    int length();

    /**
     * Reports the reading status at the given position.
     *
     * @param position
     *            position of the book
     * @return reading status of the book
     * @requires 0 &lt;= position &lt; length of this
     * @ensures statusAt is the status of the book at position in this
     */
    ReadingStatus statusAt(int position);

    /**
     * Changes the reading status of a book at the given position.
     *
     * @param position
     *            position of the book
     * @param status
     *            new reading status
     * @updates this
     * @requires 0 &lt;= position &lt; length of this and status is not null
     * @ensures this is #this with the status of the book at position changed to
     *          status
     */
    void setStatusAt(int position, ReadingStatus status);

    /**
     * Reports the review at the given position.
     *
     * @param position
     *            position of the book
     * @return review of the book, or an empty string if there is no review
     * @requires 0 &lt;= position &lt; length of this
     * @ensures reviewAt is the review of the book at position in this
     */
    String reviewAt(int position);

    /**
     * Changes the review of a book at the given position.
     *
     * @param position
     *            position of the book
     * @param review
     *            new review (empty string to remove the review)
     * @updates this
     * @requires 0 &lt;= position &lt; length of this and review is not null
     * @ensures this is #this with the review of the book at position changed to
     *          review
     */
    void setReviewAt(int position, String review);
}
