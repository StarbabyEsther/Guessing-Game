import java.util.Scanner;
import java.util.Random;

public class guessinggame {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random game = new Random();

       int secretNumber;
       int guess = 0;

       secretNumber = game.nextInt(100);

        while(guess != secretNumber){
            System.out.print("Guess a number between 1 and 100: ");
            guess = scanner.nextInt();

            if(guess < secretNumber){
                System.out.println("This number is too low, try again" + "!");
            }
            else if(guess == secretNumber){
                System.out.println("Congratulations, YOU GOT IT RIGHT" + "!");
            }
            else if(guess > secretNumber){
                System.out.println("This number is too high, try again" + "!");
            }
        }





    }
}
