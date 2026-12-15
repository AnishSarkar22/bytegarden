// SRP applied: one class per actor, and RegistrationService only coordinates the steps.
import java.util.HashMap;
import java.util.Map;

public class SrpSplit {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository();
        AuthService auth = new AuthService(repository);
        RegistrationService registration =
                new RegistrationService(repository, new WelcomeEmailService());

        registration.register("ann", "secret"); // Email to ann: welcome!
        System.out.println(auth.login("ann", "secret")); // true
        System.out.println(auth.login("ann", "wrong"));  // false
    }
}

class UserRepository { // data storage team
    private final Map<String, String> users = new HashMap<>();

    void save(String name, String password) {
        users.put(name, password);
    }

    String passwordOf(String name) {
        return users.get(name);
    }
}

class AuthService { // security team
    private final UserRepository repository;

    AuthService(UserRepository repository) {
        this.repository = repository;
    }

    boolean login(String name, String password) {
        return password.equals(repository.passwordOf(name));
    }
}

class WelcomeEmailService { // onboarding team
    void send(String name) {
        System.out.println("Email to " + name + ": welcome!");
    }
}

class RegistrationService { // coordinates, implements neither step
    private final UserRepository repository;
    private final WelcomeEmailService email;

    RegistrationService(UserRepository repository, WelcomeEmailService email) {
        this.repository = repository;
        this.email = email;
    }

    void register(String name, String password) {
        repository.save(name, password);
        email.send(name);
    }
}
