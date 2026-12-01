import java.util.Scanner;

public class Exercise4_04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch == 'A' || ch == 'a') {
                count++;
            }
        }

        System.out.println();
        System.out.println("Number of A = " + count);

        sc.close();
    }
}