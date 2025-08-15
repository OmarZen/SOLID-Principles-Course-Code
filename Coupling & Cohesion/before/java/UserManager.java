// Coupling & Cohesion - BEFORE (Java)
// Low cohesion: class mixes registration, login, password reset, and export
// High coupling: would need direct access to DB/email/file systems (simulated)
public class UserManager {
    public void register(User u) {
        System.out.println("[VALIDATE] user");
        System.out.println("[DB] insert user");
        System.out.println("[EMAIL] send welcome email");
    }
    public void login(String user, String pass) {
        System.out.println("[AUTH] verify credentials");
        System.out.println("[TOKEN] issue token");
    }
    public void resetPassword(String email) {
        System.out.println("[DB] find user by email");
        System.out.println("[EMAIL] send reset link");
    }
    public void exportUsersCsv() {
        System.out.println("[CSV] format users");
        System.out.println("[FILE] write users.csv");
    }
}

class User { private String email; public String getEmail(){return email;} public void setEmail(String e){email=e;} }
