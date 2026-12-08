import java.util.Scanner;
public class ex05_1{
    

    public static double calculateTotal(double price, int quantity) {
        return price * quantity;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double total = calculateTotal(price, quantity);

        System.out.println("Total price = " + total + " Baht");

        sc.close();
    }
}

