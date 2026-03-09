interface UserActions {

    default void logActivity(String activity) {
        System.out.println("User activity: " + activity);
    }

}

interface AdminActions {

    default void logActivity(String activity) {
        System.out.println("Admin activity: " + activity);
    }

}

class SuperAdmin implements UserActions, AdminActions {
    @Override
    public void logActivity(String activity) {
        System.out.println("SuperAdmin activity: " + activity);
    }

}

public class MainB5 {
    public static void main(String[] args) {

        SuperAdmin sa = new SuperAdmin();
        sa.logActivity("Delete user");

    }
}