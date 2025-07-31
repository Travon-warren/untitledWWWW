import java.util.Scanner;

public class b {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = input.nextLine();
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.print("Enter your GPA: ");
        double GPA = input.nextDouble();
        System.out.print("Your age is : "+ age +" and your GPA is : "+ GPA +" and your name is: " + name);

    }
}