package components.booklist;

import javax.sound.midi.Sequence;

import components.booklist.BookListKernel.ReadingStatus;
import components.sequence.Sequence1L;

/**
 * Kernel implementation of BookList using sequences.
 *
 * @convention <pre>
 * $this.titles, $this.statuses, and $this.reviews are non-null and
 * have the same length. All entries are non-null. Titles are nonempty
 * and unique (case-sensitive). Each status is a ReadingStatus value.
 * Reviews may be empty strings.
 * </pre>
 * @correspondence <pre>
 * this is the sequence of books in $this.titles, where the status
 * and review of each book are at the same position in $this.statuses
 * and $this.reviews, respectively.
 * </pre>
 */
public final class BookList1L extends BookListSecondary {

    /**
     * Book titles.
     */
    private Sequence<String> titles;

    /**
     * Reading statuses.
     */
    private Sequence<ReadingStatus> statuses;

    /**
     * Book reviews.
     */
    private Sequence<String> reviews;

    /**
     * Creates an empty representation.
     */
    private void createNewRep() {
        this.titles = new Sequence1L<>();
        this.statuses = new Sequence1L<>();
        this.reviews = new Sequence1L<>();
    }

    /**
     * No-argument constructor.
     */
    public BookList1L() {
        this.createNewRep();
    }

    @Override
    public final BookList newInstance() {
        return new BookList1L();
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(BookList source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source.getClass() == this
                .getClass() : "Violation of: source has the same dynamic type as this";

        BookList1L localSource = (BookList1L) source;
        this.titles = localSource.titles;
        this.statuses = localSource.statuses;
        this.reviews = localSource.reviews;
        localSource.createNewRep();
    }

    @Override
    public final void addBook(int position, String title) {
        assert 0 <= position && position <= this.titles
                .length() : "Violation of: 0 <= position <= length of this";
        assert title != null && !title
                .isEmpty() : "Violation of: title is non-null and nonempty";
        assert !this.hasTitle(title) : "Violation of: title is not in this";

        this.titles.add(position, title);
        this.statuses.add(position, ReadingStatus.WANT_TO_READ);
        this.reviews.add(position, "");
    }

    /**
     * Checks the representation for a title.
     *
     * @param title
     *            title to check
     * @return whether the title is present
     * @requires title is not null
     * @ensures hasTitle = (title is in this)
     */
    private boolean hasTitle(String title) {
        boolean found = false;
        int i = 0;
        while (i < this.titles.length() && !found) {
            found = this.titles.entry(i).equals(title);
            i++;
        }
        return found;
    }

    @Override
    public final String removeBook(int position) {
        assert 0 <= position && position < this.titles
                .length() : "Violation of: 0 <= position < length of this";

        String title = this.titles.remove(position);
        this.statuses.remove(position);
        this.reviews.remove(position);
        return title;
    }

    @Override
    public final String bookAt(int position) {
        assert 0 <= position && position < this.titles
                .length() : "Violation of: 0 <= position < length of this";

        return this.titles.entry(position);
    }

    @Override
    public final int length() {
        return this.titles.length();
    }

    @Override
    public final ReadingStatus statusAt(int position) {
        assert 0 <= position && position < this.titles
                .length() : "Violation of: 0 <= position < length of this";

        return this.statuses.entry(position);
    }

    @Override
    public final void setStatusAt(int position, ReadingStatus status) {
        assert 0 <= position && position < this.titles
                .length() : "Violation of: 0 <= position < length of this";
        assert status != null : "Violation of: status is not null";

        this.statuses.replaceEntry(position, status);
    }

    @Override
    public final String reviewAt(int position) {
        assert 0 <= position && position < this.titles
                .length() : "Violation of: 0 <= position < length of this";

        return this.reviews.entry(position);
    }

    @Override
    public final void setReviewAt(int position, String review) {
        assert 0 <= position && position < this.titles
                .length() : "Violation of: 0 <= position < length of this";
        assert review != null : "Violation of: review is not null";

        this.reviews.replaceEntry(position, review);
    }
}