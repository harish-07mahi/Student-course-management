package features;
import java.util.ArrayList;
import models.User;

public class UserManagement {
    private ArrayList<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getUsername());
    }

    public void deleteStudent(int userId) {
        users.removeIf(u -> u.getUserId() == userId && u.getUserType().equals("student"));
        System.out.println("Student deleted.");
    }

    public User getUserById(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) return u;
        }
        return null;
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}
