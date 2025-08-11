import java.util.Scanner;
import java.text.NumberFormat;

public class GroceryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NumberFormat currency = NumberFormat.getCurrencyInstance();

        System.out.print("Enter coupon as a decimal (e.g., 0.10 for 10%): ");
        double coupon = readDouble(sc);

        if (coupon <= 0 || coupon > 1) {
            System.out.println("Invalid coupon entered. Using 10%.");
            coupon = 0.10;
        }

        double total = 0.0;
        for (int week = 1; week <= 4; week++) {
            System.out.print("Enter grocery bill for week " + week + ": ");
            double bill = readDouble(sc);
            while (bill < 0) {
                System.out.print("Bill cannot be negative. Re-enter week " + week + ": ");
                bill = readDouble(sc);
            }
            total += bill;
        }

        double monthlyTotalNoCoupon = total;
        double weeklyAvgNoCoupon = total / 4.0;

        double discountFactor = 1.0 - coupon;
        double monthlyTotalWithCoupon = monthlyTotalNoCoupon * discountFactor;
        double weeklyAvgWithCoupon = weeklyAvgNoCoupon * discountFactor;

        System.out.println();
        System.out.println("==== Results ====");
        System.out.println("Monthly total (no coupon): " + currency.format(monthlyTotalNoCoupon));
        System.out.println("Weekly average (no coupon): " + currency.format(weeklyAvgNoCoupon));
        System.out.println("Monthly total (with coupon): " + currency.format(monthlyTotalWithCoupon));
        System.out.println("Weekly average (with coupon): " + currency.format(weeklyAvgWithCoupon));

        sc.close();
    }

    // Safe numeric input helper
    private static double readDouble(Scanner sc) {
        while (true) {
            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            } else {
                System.out.print("Please enter a valid number: ");
                sc.next(); // discard non-number
            }
        }
    }
}
