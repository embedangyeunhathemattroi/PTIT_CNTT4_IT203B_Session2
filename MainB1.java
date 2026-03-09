import java.util.function.*;

class User {
    private String username;
    private String role;

    public User(String username, String role) {
        this.username = username;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "Username: " + username + ", Role: " + role;
    }
}

public class MainB1 {
    public static void main(String[] args) {

        Predicate<User> isAdmin = user -> user.getRole().equals("ADMIN");

        Function<User, String> getUsername = user -> user.getUsername();

        Consumer<User> printUser = user -> System.out.println(user);

        Supplier<User> createUser = () -> new User("defaultUser", "USER");

        User user1 = new User("linh", "ADMIN");
        User user2 = createUser.get();

        System.out.println("Kiểm tra admin:");
        System.out.println(isAdmin.test(user1));

        System.out.println("\nUsername:");
        System.out.println(getUsername.apply(user1));

        System.out.println("\nIn thông tin user:");
        printUser.accept(user1);

        System.out.println("\nUser mặc định:");
        printUser.accept(user2);
    }
}