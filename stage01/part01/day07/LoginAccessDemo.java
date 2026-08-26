package stage01.part01.day07;

public class LoginAccessDemo {
    public static void main(String[] args) {
        boolean loggedIn = true;
        boolean admin = false;

        if (loggedIn && admin) {
            System.out.println("admin page access allowed");
        } else if (loggedIn) {
            System.out.println("user page access allowed");
        } else {
            System.out.println("login required");
        }
    }
}
