import java.util.Scanner;

/**
 * math
 */
public class math {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int a,b;
        System.out.print("Enter number: ");
        a = scan.nextInt();

        System.out.print("Enter number: ");
        b = scan.nextInt();

        System.out.println("Mixnumber :"+Math.max(a,b));
        System.out.println("minnumber :"+Math.min(a,b));
        System.out.println("power :"+Math.pow(a,2));



    }
}