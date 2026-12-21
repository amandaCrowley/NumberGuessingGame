import java.util.Random;

public class MainGame {
    public static void main(String[] args) {
        boolean playAgain = true;

        while (playAgain) {
            System.out.println("""
                            Welcome to the Number Guessing Game!\r
                            I'm thinking of a number between 1 and 100.\r
                            You have 5 chances to guess the correct number. \r

                            Please select your difficulty level: \r
                            1 . Easy (10 chances) \r
                            2 . Medium (5 chances) \r
                            3 . Hard (3 chances) \r

                            Enter your choice (1,2,or 3):
                    """);

            int choice = Integer.parseInt(System.console().readLine());

            while (choice < 1 || choice > 3) {
                System.out.println("Error: Please enter a valid choice from 1 to 3.");

                //Must enter a valid choice
                choice = Integer.parseInt(System.console().readLine());
            }

            Random rand = new Random();
            int randomNum = rand.nextInt(1, 101); //Random number between 1 and 100
            int numberChances = 0;

            // The number of chances will change depending on the difficulty that the user has selected
            numberChances = switch (choice) {
                case 1 -> 10; //Difficulty = 1 then user gets 10 chances
                case 2 -> 5;
                default -> 3;
            };

            int userGuess = 0; // Number user entered as their guess
            int numberOfGuesses = 0; //Number of times the user has guessed

            while (numberChances > 0) {

                System.out.println("Please enter your guess:");

                userGuess = Integer.parseInt(System.console().readLine()); //Player enters their guess
                numberOfGuesses++; // Increment the users guess count

                //Successful guess
                if (userGuess == randomNum) {
                    System.out
                            .println(
                                    "Congratulations! You guessed the correct number in " + numberOfGuesses
                                            + " attempts.");
                    break;
                }

                //Unsuccessful guess - Tell user if their guess is higher or lower than the random number
                if (userGuess > randomNum) {
                    System.out.println("Incorrect! The number is less than " + userGuess);
                } else {
                    System.out.println("Incorrect! The number is greater than " + userGuess);
                }

                numberChances--; //Decrement the number of chances left
            }

            System.out.println("Do you want to play again? Y/N");
            String answer = System.console().readLine();

            if (answer.equalsIgnoreCase("N")) {
                playAgain = false;
                System.out.println("Thanks for playing!");
            }
        }
    }
}