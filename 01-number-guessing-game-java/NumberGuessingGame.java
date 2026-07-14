import java.util.Random;
import java.util.Scanner;

/**
 * Number Guessing Game
 * Generates a random number and lets the user guess it with hints.
 * Author: Mahnoor Shahbaz
 */
public class NumberGuessingGame {

    // ─── CONSTANTS ───────────────────────────────────────────
    static final int MIN_NUMBER = 1;
    static final int MAX_NUMBER = 100;

    // ─── GENERATE SECRET NUMBER ───────────────────────────────
    public static int generateSecretNumber() {
        Random random = new Random();
        return random.nextInt(MAX_NUMBER) + MIN_NUMBER;
    }

    // ─── GET USER GUESS ───────────────────────────────────────
    public static int getUserGuess(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number between "
                    + MIN_NUMBER + " and " + MAX_NUMBER + ".");
            scanner.next();
        }
        return scanner.nextInt();
    }

    // ─── GIVE HINT TO USER ────────────────────────────────────
    public static void giveHint(int guess, int secretNumber) {
        if (guess > secretNumber) {
            System.out.println("Too High! Try lower.");
        } else {
            System.out.println("Too Low! Try higher.");
        }
    }

    // ─── PLAY GAME ────────────────────────────────────────────
    public static void playGame(Scanner scanner) {
        int secretNumber = generateSecretNumber();
        int attempts     = 0;
        boolean guessed  = false;

        System.out.println("================================================");
        System.out.println("           NUMBER GUESSING GAME                 ");
        System.out.println("================================================");
        System.out.println("I have picked a number between "
                + MIN_NUMBER + " and " + MAX_NUMBER + ".");
        System.out.println("Can you guess it?");
        System.out.println("------------------------------------------------");

        while (!guessed) {
            System.out.print("Enter your guess: ");
            int guess = getUserGuess(scanner);
            attempts++;

            if (guess == secretNumber) {
                System.out.println("------------------------------------------------");
                System.out.println("Correct! The number was " + secretNumber + ".");
                System.out.println("You guessed it in " + attempts + " attempts!");
                System.out.println("================================================");
                guessed = true;
            } else {
                giveHint(guess, secretNumber);
            }
        }
    }

    // ─── MAIN METHOD ──────────────────────────────────────────
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        playGame(scanner);
        scanner.close();
    }
}


