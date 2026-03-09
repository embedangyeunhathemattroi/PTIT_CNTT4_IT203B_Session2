@FunctionalInterface
interface UserProcessor {
    String process(UserB6 u);
}

class UserUtils {

    public static String convertToUpperCase(UserB6 u) {
        return u.getUsername().toUpperCase();
    }

}

class UserB6 {
    private String username;

    public UserB6(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class MainB6 {

    public static void main(String[] args) {

        UserProcessor processor = UserUtils::convertToUpperCase;

        UserB6 user = new UserB6("linh");

        String result = processor.process(user);

        System.out.println(result);
    }

}