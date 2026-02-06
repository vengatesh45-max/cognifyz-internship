import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter String: ");
        String str = scanner.nextLine();

        String rev = new StringBuilder(str).reverse().toString();

        if (str.equals(rev))
        {
            System.out.println("The given input is a palindrome.");
        }
        else
        {
            System.out.println("The given input is not a palindrome.");
        }

        scanner.close();
    }
}

