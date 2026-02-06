import java.util.Random;
import java.util.Scanner;

public class RandomPasswordGenerator {

    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()-_=+<>?";

        String allowedChars = "";

        System.out.print("Enter desired password length: ");
        int length = scanner.nextInt();

        System.out.print("Include lowercase letters? (yes/no): ");
        String includeLower = scanner.next();

        System.out.print("Include uppercase letters? (yes/no): ");
        String includeUpper = scanner.next();

        System.out.print("Include numbers? (yes/no): ");
        String includeNumbers = scanner.next();

        System.out.print("Include special characters? (yes/no): ");
        String includeSpecial = scanner.next();

        if (includeLower.equalsIgnoreCase("yes"))
        {
            allowedChars += lowercase;
        }
        if (includeUpper.equalsIgnoreCase("yes")) 
        {
            allowedChars += uppercase;
        }
        if (includeNumbers.equalsIgnoreCase("yes")) 
        {
            allowedChars += numbers;
        }
        if (includeSpecial.equalsIgnoreCase("yes")) 
        {
            allowedChars += specialChars;
        }

        if (allowedChars.isEmpty()) 
        {
            System.out.println("Error: You must select at least one character type.");
            return;
        }

        String password = "";

        for (int i = 0; i < length; i++) 
        {
            int index = random.nextInt(allowedChars.length());
            password += allowedChars.charAt(index);
        }

        System.out.println("Generated Password: " + password);

        scanner.close();
    }
}
