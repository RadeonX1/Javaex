import java.util.Scanner;

public class Exercise4_02 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter text :");
        String text = scan.nextLine();

        System.out.println("Length = " +text.length());
        System.out.println("First = " +text.charAt(0));
        System.out.println("last = " +text.charAt(text.length() -1));
        System.out.println("Upper = " + text.toUpperCase());
        System.out.println("Lower = " + text.toLowerCase());
        System.out.println("First 3 Characters = " + text.substring(0,3));

    }
}
