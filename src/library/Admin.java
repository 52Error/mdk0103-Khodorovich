
package library;

public class Admin extends User {

    public Admin(String name) {
        super(name);
    }

    public void addToBlacklist(Reader reader) {
        reader.setBlacklisted(true);
        System.out.println(reader.getName() + " added to blacklist.");
    }

    @Override
    public void showRole() {
        System.out.println("Role: Admin");
    }
}
