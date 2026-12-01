import javax.swing.JOptionPane;

public class VATCalculator {

    public static double calculateVAT(double price, double vatPercent) {
        return price * (vatPercent / 100);
    }

    public static double calculateTotalPrice(double price, double vat) {
        return price + vat;
    }

    public static void start() {
        String priceInput = JOptionPane.showInputDialog("Enter Product:");
        double price = Double.parseDouble(priceInput);

        String vatInput = JOptionPane.showInputDialog("Enter VAT Percent:");
        double vatPercent = Double.parseDouble(vatInput);

        double vat = calculateVAT(price, vatPercent);
        double totalPrice = calculateTotalPrice(price, vat);

        JOptionPane.showMessageDialog(null, 
            "Product Price: " + price + " Bath\n" +
            "VAT (" + vatPercent + "%): " + String.format("%.2f", vat) + " Bath\n" +
            "Total Price: " + totalPrice + " Bath",
            "VAT Calculator", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        start();
        // System.out.println("VAT Calculator");
        // VATCalculator calculator = new VATCalculator();
        // calculator.start();
    }
}
