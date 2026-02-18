
package library;

public class Librarian extends User {

    public Librarian(String name) {
        super(name);
    }

    public void issueBook(Reader reader, Book book) {
        if (!reader.isBlacklisted() && book.isAvailable()) {
            book.setAvailable(false);
            System.out.println("Book issued to " + reader.getName());
        } else {
            System.out.println("Cannot issue book.");
        }
    }

    @Override
    public void showRole() {
        System.out.println("Role: Librarian");
    }
}
