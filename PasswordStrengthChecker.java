import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = scanner.nextLine();

        int strengthScore = 0;

        if (password.length() >= 8) 
        {
            strengthScore++;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) 
        {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) 
            {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) 
            {
                hasLower = true;
            } else if (Character.isDigit(ch)) 
            {
                hasDigit = true;
            } else 
            {
                hasSpecial = true;
            }
        }

        if (hasUpper) strengthScore++;
        if (hasLower) strengthScore++;
        if (hasDigit) strengthScore++;
        if (hasSpecial) strengthScore++;

        System.out.println("\nPassword Analysis:");

        if (strengthScore <= 2) 
        {
            System.out.println("Strength: WEAK");
        } else if (strengthScore <= 4) 
        {
            System.out.println("Strength: MEDIUM");
        } else 
        {
            System.out.println("Strength: STRONG");
        }

        if (!hasUpper) System.out.println("- Add at least one uppercase letter");
        if (!hasLower) System.out.println("- Add at least one lowercase letter");
        if (!hasDigit) System.out.println("- Add at least one number");
        if (!hasSpecial) System.out.println("- Add at least one special character");
        if (password.length() < 8) System.out.println("- Password should be at least 8 characters long");

        scanner.close();
    }
}
