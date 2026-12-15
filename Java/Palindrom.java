
import java.util.Scanner;

public class Palindrom {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int x = sc.nextInt();

        int original = x;
        int rev = 0;

        while (x > 0) {

            int rem = x % 10;

            rev = rev * 10 + rem;

            x = x / 10;
        }

        if (original == rev) {
            System.out.println(original + " is a Palindrome Number");
        } else {
            System.out.println(original + " is not a Palindrome Number");
        }

        sc.close();
    }
}
