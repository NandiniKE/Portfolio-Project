package components.booklist;

/**
 * Secondary methods for BookList.
 */
public abstract class BookListSecondary implements BookList {

    /**
     * Finds the position of a book.
     *
     * @param title
     *            title to search for
     * @return position of the book, or -1 if not found
     * @requires title is not null
     * @ensures findBook is the position of title in this, or -1 if not found
     */
    private int findBook(String title) {
        assert title != null : "Violation of: title is not null";

        int position = 0;
        while (position < this.length()
                && !this.bookAt(position).equals(title)) {
            position++;
        }
        if (position == this.length()) {
            position = -1;
        }
        return position;
    }

    @Override
    public final boolean contains(String title) {
        assert title != null : "Violation of: title is not null";

        return this.findBook(title) != -1;
    }

    @Override
    public final void moveBook(int from, int to) {
        assert 0 <= from && from < this
                .length() : "Violation of: 0 <= from < length of this";
        assert 0 <= to && to < this
                .length() : "Violation of: 0 <= to < length of this";

        ReadingStatus status = this.statusAt(from);
        String review = this.reviewAt(from);
        String title = this.removeBook(from);
        this.addBook(to, title);
        this.setStatusAt(to, status);
        this.setReviewAt(to, review);
    }

    @Override
    public final void setStatus(String title, ReadingStatus status) {
        assert title != null : "Violation of: title is not null";
        assert this.contains(title) : "Violation of: title is in this";
        assert status != null : "Violation of: status is not null";

        int position = this.findBook(title);
        this.setStatusAt(position, status);
    }

    @Override
    public final ReadingStatus getStatus(String title) {
        assert title != null : "Violation of: title is not null";
        assert this.contains(title) : "Violation of: title is in this";

        int position = this.findBook(title);
        return this.statusAt(position);
    }

    @Override
    public final void writeReview(String title, String review) {
        assert title != null : "Violation of: title is not null";
        assert this.contains(title) : "Violation of: title is in this";
        assert review != null : "Violation of: review is not null";

        int position = this.findBook(title);
        this.setReviewAt(position, review);
    }

    @Override
    public final String getReview(String title) {
        assert title != null : "Violation of: title is not null";
        assert this.contains(title) : "Violation of: title is in this";

        int position = this.findBook(title);
        return this.reviewAt(position);
    }

    @Override
    public final String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < this.length(); i++) {
            if (i > 0) {
                result.append(", ");
            }
            result.append(this.bookAt(i));
            result.append(" (");
            result.append(this.statusAt(i));
            result.append("): ");
            result.append(this.reviewAt(i));
        }
        result.append("]");
        return result.toString();
    }

    @Override
    public final boolean equals(Object obj) {
        boolean equal = false;
        if (BookList.class.isInstance(obj)) {
            BookList other = (BookList) obj;
            equal = this.length() == other.length();
            int i = 0;
            while (equal && i < this.length()) {
                equal = this.bookAt(i).equals(other.bookAt(i))
                        && this.statusAt(i) == other.statusAt(i)
                        && this.reviewAt(i).equals(other.reviewAt(i));
                i++;
            }
        }
        return equal;
    }

    @Override
    public final int hashCode() {
        final int base = 31;
        int result = 0;
        for (int i = 0; i < this.length(); i++) {
            result = base * result + this.bookAt(i).hashCode();
            result = base * result + this.statusAt(i).hashCode();
            result = base * result + this.reviewAt(i).hashCode();
        }
        return result;
    }
}
