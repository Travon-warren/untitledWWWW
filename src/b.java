import java.util.Scanner;

public class b {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter the first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        double num2 = scanner.nextDouble();


        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;


        Double quotient = (num2 != 0) ? (num1 / num2) : null;
        Double remainder = (num2 != 0) ? (num1 % num2) : null;


        double max = Math.max(num1, num2);

        // Output the results
        System.out.println("\nResults:");
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);

        if (quotient != null) {
            System.out.println("Quotient: " + quotient);
            System.out.println("Remainder: " + remainder);
        } else {
            System.out.println("Cannot divide by zero.");
        }

        System.out.println("Greater number: " + max);


        scanner.close();
    }
}