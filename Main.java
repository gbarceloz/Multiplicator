import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        System.out.print("Enter a number: ");
        int originalNumber = scanner.nextInt();

        calculator.number = originalNumber;
        calculator.doubleNumber();

        System.out.println("The double of " + originalNumber + " is " + calculator.number);

        scanner.close();
    }
}
