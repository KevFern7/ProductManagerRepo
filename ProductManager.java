public class ProductManager {

    public static void main(String[] args) {
        System.out.println("Welcome to Product Manager!");
    }

    // This method calculates a discount for a given price and percentage
    public double calculateDiscount(double price, double percentage) {
        return price - (price * (percentage / 100));
    }
}

// This class manages product information and discounts

