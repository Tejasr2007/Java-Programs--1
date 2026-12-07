import java.util.Scanner;

public class ShoppingCart{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double price , subtotal = 0;
        int quantity;

        for(int i = 1 ; i <= 6 ; i ++){
            System.out.println("enter the price of the product "+ i +" : ");
            price = sc.nextDouble();
            System.out.println("Enter the quantity : ");
            quantity = sc.nextInt();

            subtotal = subtotal + (price * quantity);
        }
        double gst = subtotal * 18 / 100;
        double discount = 0;
        if(subtotal > 3000){
            discount = subtotal * 5 / 100;
        }
        double finalbill = subtotal + gst - discount;

        System.out.println("subtotal : " +subtotal);
        System.out.println("GST : " +gst);
        System.out.println("Discount : " +discount);
        System.out.println("Final bill : " +finalbill);

        sc.close();

    }
}