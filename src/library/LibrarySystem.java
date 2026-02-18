
package library;

public class LibrarySystem {
    public static void main(String[] args) {

        Catalog catalog = new Catalog();
        Book book1 = new Book("1984", "George Orwell");
        Book book2 = new Book("War and Peace", "Leo Tolstoy");

        catalog.addBook(book1);
        catalog.addBook(book2);

        Reader reader = new Reader("Ivan");
        Librarian librarian = new Librarian("Anna");
        Admin admin = new Admin("Sergey");

        Book foundBook = catalog.findByTitle("1984");

        if (foundBook != null) {
            Order order = new Order(reader, foundBook);
            System.out.println(order);

            librarian.issueBook(reader, foundBook);
        }

        admin.addToBlacklist(reader);
        librarian.issueBook(reader, book2);
    }
}
