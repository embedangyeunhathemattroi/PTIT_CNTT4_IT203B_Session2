import java.util.*;
import java.util.function.*;

class User {
    private String username;

    public User() {
        this.username = "defaultUser";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class MainB4 {
    public static void main(String[] args) {

        List<User> users = new ArrayList<>();
        users.add(new User("linh"));
        users.add(new User("an"));
        users.add(new User("minh"));

        Function<User, String> getName = User::getUsername;

        Consumer<String> print = System.out::println;

        Supplier<User> createUser = User::new;
        for (User u : users) {
            print.accept(getName.apply(u));
        }

        User newUser = createUser.get();
        print.accept(newUser.getUsername());
    }
}