import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE SEGURIDAD ===");
        System.out.println("1. Validar complejidad de contraseña");
        System.out.println("2. Calculate Discount");
        System.out.println("3. Salir");
        System.out.print("Elige una opción: ");

        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1:
                ejecutarValidador(scanner);
                break;

            case 2:
                System.out.println("--- DISCOUNT CALCULATOR ---");
                System.out.print("Enter customer type (e.g., VIP, STUDENT, MANAGER): ");
                String type = scanner.nextLine();

                System.out.print("Enter purchase amount: $");
                double amount = scanner.nextDouble();

                DiscountCalculator calculator = new DiscountCalculator();
                double finalTotal = calculator.calculateDiscount(type, amount);

                System.out.println("---------------------------------");
                System.out.println("Amount to pay: $" + finalTotal);
                System.out.println("---------------------------------");
                break;

            case 3:
                System.out.println("Cerrando el sistema...");
                break;

            default:
                System.out.println("Opción no válida.");
        }

        scanner.close();

    }
    public static void ejecutarValidador(Scanner scanner) {
        System.out.print("\nIngresa la contraseña a evaluar: ");
        String password = scanner.nextLine();

        // Aquí es donde mandamos a llamar a tu otra clase
        String resultado = PasswordValidator.clasificarContrasena(password);

        System.out.println("Resultado: La contraseña '" + password + "' es " + resultado);
    }
}