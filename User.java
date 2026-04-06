public class User {
    // Encapsulated data for a User
    private int id;
    private String name;

    // Constructor to set up user data when they register
    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter methods
    public int getId() { return id; }
    public String getName() { return name; }

    // toString method to display user data uniformly
    @Override
    public String toString() {
        return "User ID: " + id + " | Name: " + name;
    }
}
