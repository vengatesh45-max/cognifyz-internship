
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Currency Selection
        System.out.println("Enter base currency (USD, INR, EUR): ");
        String baseCurrency = scanner.nextLine().toUpperCase();

        System.out.println("Enter target currency (USD, INR, EUR): ");
        String targetCurrency = scanner.nextLine().toUpperCase();

        // 2. Amount Input
        System.out.println("Enter amount to convert: ");
        double amount = scanner.nextDouble();

        // 3. Currency Rates (example rates, replace with API for real-time)
        double exchangeRate = getExchangeRate(baseCurrency, targetCurrency);

        // 4. Currency Conversion
        double convertedAmount = amount * exchangeRate;

        // 5. Display Result
        System.out.printf("%.2f %s = %.2f %s%n", amount, baseCurrency, convertedAmount, targetCurrency);
        
        scanner.close();
    }

    // Method to fetch exchange rate (simplified)
    public static double getExchangeRate(String base, String target) {
        // Example rates (static)
        if(base.equals("USD") && target.equals("INR")) return 83.50;
        if(base.equals("INR") && target.equals("USD")) return 0.012;
        if(base.equals("USD") && target.equals("EUR")) return 0.94;
        if(base.equals("EUR") && target.equals("USD")) return 1.06;
        if(base.equals(target)) return 1.0; // same currency

        // Default rate if unknown
        System.out.println("Exchange rate not found. Using 1.0 as default.");
        return 1.0;
    }
}