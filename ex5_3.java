import java.util.Scanner;

public class ex5_3 {
        public static double calculateTotal(double price, int quantity) {
        return price * quantity;
    }

    public static double calculateDiscount(double total) {
        if (total >= 2000) {
            return total * 0.15;
        } else if (total >= 1000) {
            return total * 0.10;
        } else if (total >= 500) {
            return total * 0.05;
        } else {
            return 0;
        }
    }

    public static double calculateNetPrice(double total, double discount) {
        return total - discount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double total = calculateTotal(price, quantity);
        double discount = calculateDiscount(total);
        double netPrice = calculateNetPrice(total, discount);

        System.out.println("\n========== RECEIPT ==========");
        System.out.println("Product: " + name);
        System.out.printf("Total: %.2f Baht%n", total);
        System.out.printf("Discount: %.2f Baht%n", discount);
        System.out.printf("Net price: %.2f Baht%n", netPrice);
        System.out.println("=============================");

        sc.close();
    }
}
