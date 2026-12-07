
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance, amount;
        double minimumBalance = 1000;

        System.out.print("Enter account balance: ");
        balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        amount = sc.nextDouble();

        if (balance < minimumBalance) {

            System.out.println("Minimum balance not maintained");

        } else if (amount <= 0) {

            System.out.println("Invalid withdrawal amount");

        } else if (amount > balance) {

            System.out.println("Insufficient funds");

        } else if (balance - amount < minimumBalance) {

            System.out.println("Minimum balance should be maintained");

        } else {

            balance = balance - amount;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }
}
