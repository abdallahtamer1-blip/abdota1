package entity;

public class QAEngineer extends User {
    // This constructor MUST take 3 arguments to fix the AuthService error
    public QAEngineer(String name, String email, String role) {
        super(name, email, role); // Passes all 3 to the User parent class
    }
}