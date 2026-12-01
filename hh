
import java.util.Scanner;

public class Exercise4_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String user, pass;

        System.out.print("Enter username: ");
        user = sc.nextLine();

        System.out.print("Enter password: ");
        pass = sc.nextLine();

        if (user.equals("admin") && pass.equals("1234")) {
            System.out.println("Login Success");
        } else {
            System.out.println("Login Failed");
        }

        sc.close();
    }
}
