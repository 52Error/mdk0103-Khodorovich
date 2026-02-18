
package library;

public abstract class User {
    protected String name;

    public User(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void showRole();

    @Override
    public String toString() {
        return "User{name='" + name + "'}";
    }
}
