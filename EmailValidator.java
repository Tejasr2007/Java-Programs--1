
import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int dot = email.lastIndexOf('.');

        if (email.contains(" ")) {
            System.out.println("Invalid Email");
        } else if (at <= 0 || dot <= at + 1 ||
                   dot == email.length() - 1) {
            System.out.println("Invalid Email");
        } else {
            System.out.println("Valid Email");
        }

        sc.close();
    }
}
