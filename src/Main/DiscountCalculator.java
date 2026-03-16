public class DiscountCalculator {

    public double calculateDiscount(String customerType, double amount) {

        double discountRate = switch (customerType.toUpperCase()) {
            case "MANAGER"          -> 0.40;
            case "REGULAR_EMPLOYEE" -> 0.35;
            case "PLATINUM"         -> 0.30;
            case "VIP"              -> 0.25;
            case "RETIREE"          -> 0.22;
            case "GOLD"             -> 0.20;
            case "STUDENT"          -> 0.18;
            case "SILVER"           -> 0.15;
            case "GOVERNMENT"       -> 0.12;
            case "BRONZE"           -> 0.10;
            case "NEW"              -> 0.05;
            case "OCCASIONAL"       -> 0.00;
            default                 -> 0.00;
        };

        return amount * (1 - discountRate);
    }

    public static void main(String[] args) {
        DiscountCalculator calculator = new DiscountCalculator();

        double totalToPay = calculator.calculateDiscount("vip", 1000.0);

        System.out.println("Total to pay after discount: $" + totalToPay);
    }
}