// SRP violation: login, welcome e-mail and storage share one class and one set of state.
import java.util.HashMap;
import java.util.Map;

public class SrpMixed {
    public static void main(String[] args) {
        UserService service = new UserService();
        service.register("ann", "secret"); // Email to ann: welcome!
        System.out.println(service.login("ann", "secret")); // true
    }
}

class UserService {
    private final Map<String, String> users = new HashMap<>(); // storage

    void register(String name, String password) {
        users.put(name, password);                              // storage
        System.out.println("Email to " + name + ": welcome!");  // onboarding
    }

    boolean login(String name, String password) {              // security
        return password.equals(users.get(name));
    }
}
