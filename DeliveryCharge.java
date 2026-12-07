
import java.util.Scanner;

public class DeliveryCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter distance: ");
        int distance = sc.nextInt();

        System.out.print("Are you a member? (yes/no): ");
        String member = sc.next();

        double charge = 0;

        if (amount < 500) {
            charge = 40;

            if (distance > 5) {
                charge = charge + (distance - 5) * 10;
            }
        }

        if (member.equalsIgnoreCase("yes")) {
            charge = charge * 0.5;
        }

        System.out.println("Delivery Charge: " + charge);
        System.out.println("Final Amount: " + (amount + charge));

        sc.close();
    }
}
