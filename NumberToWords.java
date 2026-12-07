
import java.util.Scanner;

public class NumberToWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] words = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine"
        };

        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("Invalid Number");
        } else {
            int[] digits = new int[3];

            digits[0] = n / 100;
            digits[1] = (n / 10) % 10;
            digits[2] = n % 10;

            for (int i = 0; i < 3; i++) {
                System.out.print(words[digits[i]] + " ");
            }
        }

        sc.close();
    }
}
