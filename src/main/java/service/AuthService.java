package service;

import dao.UserDAO;
import entity.*;

public class AuthService {
    // Connects the Service to the Data Access Object
    private UserDAO userDAO = new UserDAO();

    public void registerUser(String name, String email, String role) {
        User newUser;
        // Fixes the "3 arguments" error from your screenshot
        switch (role) {
            case "Scrum Master": newUser = new ScrumMaster(name, email, role); break;
            case "Developer": newUser = new Developer(name, email, role); break;
            default: newUser = new Stakeholder(name, email, role); break;
        }
        userDAO.addUser(newUser);
    }

    public User login(String email) {
        // Queries the Database via the DAO
        return userDAO.getUserByEmail(email);
    }
}