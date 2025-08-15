// Coupling & Cohesion - AFTER (Java)
// Higher cohesion: separate services for auth, email, export, and user ops
// Lower coupling: business class depends on small interfaces

interface Validator { void validate(User u); }
interface UserRepository { void save(User u); }
interface Notifier { void sendWelcome(User u); void sendReset(String email); }
interface Exporter { void exportCsv(); }
interface AuthService { void login(String user, String pass); }

class UserService {
    private final Validator validator;
    private final UserRepository repo;
    private final Notifier notifier;
    private final Exporter exporter;

    public UserService(Validator v, UserRepository r, Notifier n, Exporter e) {
        this.validator = v; this.repo = r; this.notifier = n; this.exporter = e;
    }

    public void register(User u) {
        validator.validate(u);
        repo.save(u);
        notifier.sendWelcome(u);
    }

    public void resetPassword(String email) { notifier.sendReset(email); }
    public void exportUsersCsv() { exporter.exportCsv(); }
}

class User { private String email; public String getEmail(){return email;} public void setEmail(String e){email=e;} }
