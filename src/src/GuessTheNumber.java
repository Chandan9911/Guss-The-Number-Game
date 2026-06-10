package src;

import java.util.Random;
import java.util.Scanner;
 

 
public class GuessTheNumber {

    public static void main(String[] args) {
        Random rand = new Random();
        int randomNumber = rand.nextInt(100) + 1; // Random number between 1 and 100
        Scanner sc = new Scanner(System.in);

        System.out.println("🎯 Welcome to Guess the Number!");
        System.out.println("I have chosen a number between 1 and 100.");
        System.out.println("Try to guess it!");

        int attempts = 0;
        int guess;

        // Loop until the correct number is guessed
        while (true) {
            System.out.print("👉 Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < randomNumber) {
                System.out.println("📉 Too low! Try again.");
            } else if (guess > randomNumber) {
                System.out.println("📈 Too high! Try again.");
            } else {
                System.out.println("🎉 Congratulations! You guessed the number in " + attempts + " attempts.");
                break; // Exit the loop when guessed correctly
            }
        }

        sc.close();
    }
}
