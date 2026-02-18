
package library;

public class Order {
    private Reader reader;
    private Book book;

    public Order(Reader reader, Book book) {
        this.reader = reader;
        this.book = book;
    }

    public Reader getReader() {
        return reader;
    }

    public void setReader(Reader reader) {
        this.reader = reader;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public String toString() {
        return "Order{" +
                "reader=" + reader.getName() +
                ", book=" + book.getTitle() +
                '}';
    }
}
