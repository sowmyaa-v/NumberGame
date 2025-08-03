import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int maxRounds = 3;
        int maxAttempts = 5;
        int totalScore = 0;

        System.out.println("---------------------------------------------");
        System.out.println("Hello, Welcome to the Number Guessing Game!");

        for(int round = 1; round <= maxRounds; round++ ){
            int numberToGuess = random.nextInt(100) + 1;
            int attemptsLeft = maxAttempts;
            boolean guessedCorrectly = false;

            System.out.println("\nRound " +round+ " - Guess the number between 1 and 100!");

            while(attemptsLeft > 0){
                System.out.println("Enter your guess: ");
                int guess = sc.nextInt();

                if(guess == numberToGuess){
                    System.out.println("Correct! You've guessed the number :D");
                    guessedCorrectly = true;
                    totalScore += attemptsLeft * 10; //score is calculated based on remaining attempts
                    break;
                }
                else if(guess < numberToGuess){
                    System.out.println("Too low!");
                }
                else{
                    System.out.println("Too high!");;
                }

                attemptsLeft--;
                System.out.println("Attempts Left: "+attemptsLeft);
            }

            if(!guessedCorrectly){
                System.out.println("You've run out of attempts! The number was: "+numberToGuess);
            }

            System.out.println("Do you want to play another round? (yes/no): ");
            String playAgain = sc.next().toLowerCase();
            if(!playAgain.equals("yes")){
                break;
            }
        }
            System.out.println("\n Game Over! Your total score is: "+ totalScore);
            sc.close();
        
    }
}
