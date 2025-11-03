import java.util.Scanner;

public class GuessMyNumberGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Guessing Game...");
        System.out.print("Enter the largest number: ");
        int max = input.nextInt();

        System.out.println("Pick a number between 1 and " + max + " but don’t tell me.");

        int maxGuesses = (int) Math.ceil(Math.log(max) / Math.log(2));
        System.out.println("I can guess your number in " + maxGuesses + " guesses.");

        int low = 1;
        int high = max;
        int guessCount = 0;
        boolean found = false;

        while (low <= high) {
            int guess = (low + high) / 2;
            guessCount++;

            System.out.println("Guess #" + guessCount + ": Is your number " + guess + "? (y/n)");
            String answer = input.next().toLowerCase();

            if (answer.equals("y")) {
                System.out.println("I guessed your number in " + guessCount + " guesses!");
                found = true;
                break;
            } else if (answer.equals("n")) {
                System.out.println("Is your number higher or lower than " + guess + "? (h/l)");
                String hint = input.next().toLowerCase();

                if (hint.equals("h")) {
                    low = guess + 1;
                } else if (hint.equals("l")) {
                    high = guess - 1;
                } else {
                    System.out.println("Invalid input! Please enter 'h' or 'l'.");
                    break;
                }

                if (low > high) {
                    System.out.println("Hmm... something doesn’t add up. Are you sure about your answers?");
                    break;
                }
            } else {
                System.out.println("Invalid input! Please enter 'y' or 'n'.");
                break;
            }
        }

        if (!found && low <= high) {
            System.out.println("Game over. I couldn’t guess your number.");
        }

        input.close();
    }
}
