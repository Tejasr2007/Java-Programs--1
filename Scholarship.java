
import java.util.Scanner;

public class Scholarship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        System.out.print("Enter attendance: ");
        double attendance = sc.nextDouble();

        System.out.print("Enter family income: ");
        double income = sc.nextDouble();

        if (marks >= 80 && attendance >= 85 &&
            income <= 250000) {
            System.out.println("Eligible for Scholarship");
        } else {
            System.out.println("Not Eligible");
        }

        sc.close();
    }
}
