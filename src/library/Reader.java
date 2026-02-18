
package library;

public class Reader extends User {
    private boolean blacklisted;

    public Reader(String name) {
        super(name);
        this.blacklisted = false;
    }

    public boolean isBlacklisted() {
        return blacklisted;
    }

    public void setBlacklisted(boolean blacklisted) {
        this.blacklisted = blacklisted;
    }

    @Override
    public void showRole() {
        System.out.println("Role: Reader");
    }
}
