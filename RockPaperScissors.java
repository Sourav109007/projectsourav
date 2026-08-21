import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter your choice (rock, paper, or scissors): ");
        String userChoice = scanner.nextLine().trim().toLowerCase();

        String[] options = {"rock", "paper", "scissors"};
        String computerChoice = options[random.nextInt(options.length)];

        System.out.println("Computer chose: " + computerChoice);

        if (userChoice.equals(computerChoice)) {
            System.out.println("It's a tie!");
        } else if (userChoice.equals("rock") && computerChoice.equals("scissors")) {
            System.out.println("You win! Rock beats scissors.");
        } else if (userChoice.equals("paper") && computerChoice.equals("rock")) {
            System.out.println("You win! Paper beats rock.");
        } else if (userChoice.equals("scissors") && computerChoice.equals("paper")) {
            System.out.println("You win! Scissors beats paper.");
        } else if (userChoice.equals("rock") || userChoice.equals("paper") || userChoice.equals("scissors")) {
            System.out.println("You lose! " + capitalize(computerChoice) + " beats " + userChoice + ".");
        } else {
            System.out.println("Invalid choice. Please enter rock, paper, or scissors.");
        }

        scanner.close();
    }

    private static String capitalize(String word) {
        if (word == null || word.isEmpty()) {
            return word;
        }
        return word.substring(0, 1).toUpperCase() + word.substring(1);
    }
}
