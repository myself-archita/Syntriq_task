import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int target = rand.nextInt(100) + 1; // 1-100
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Number Guessing Game!");
        int guess = 0;
        int attempts = 0;

        while (guess != target) {
            System.out.print("Enter your guess (1-100): ");
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                scanner.next();
                continue;
            }
            guess = scanner.nextInt();
            attempts++;

            if (guess < target) {
                System.out.println("Too low, try again.");
            } else if (guess > target) {
                System.out.println("Too high, try again.");
            } else {
                System.out.println("Congratulations! You guessed the number in " + attempts + " attempts.");
            }
        }

        scanner.close();
    }
}
