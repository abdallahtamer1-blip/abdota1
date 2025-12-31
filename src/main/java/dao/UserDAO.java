package dao;

import entity.User;
import storage.Database;

public class UserDAO {
    // This method is required by AuthService to save new users
    public void addUser(User user) {
        Database.users.add(user);
    }

    public User getUserByEmail(String email) {
        for (User user : Database.users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }
}