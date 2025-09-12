import java.util.Random;
import java.util.Scanner;

public class GuesstheNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int lowerBound = 1;
        int upperBound = 100;
        int numberToGuess = random.nextInt(upperBound - lowerBound + 1) + lowerBound;

        int maxAttempts = 7; // limit attempts
        int attempts = 0;
        boolean hasGuessed = false;

        System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("I have picked a number between " + lowerBound + " and " + upperBound + ".");
        System.out.println("You have " + maxAttempts + " attempts to guess it.\n");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            
            if (!scanner.hasNextInt()) {
                System.out.println("⚠ Invalid input! Please enter a number.");
                scanner.next(); // clear invalid input
                continue;
            }

            int guess = scanner.nextInt();
            attempts++;

            if (guess == numberToGuess) {
                System.out.println(" Congratulations! You guessed the number in " + attempts + " attempts.");
                hasGuessed = true;
                break;
            } else if (guess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println(" Too high! Try again.");
            }

            System.out.println("Attempts left: " + (maxAttempts - attempts));
        }

        if (!hasGuessed) {
            System.out.println("\n Sorry, you've used all your attempts. The number was: " + numberToGuess);
        }

        scanner.close();
    }
}

