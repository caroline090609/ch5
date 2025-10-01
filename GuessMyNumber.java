import java.util.Random;
import java.util.Scanner;
public class GuessMyNumber {
    public static void main(String arngs[]){
        //pick a random number
        
        Random random = new Random ();
        
        int number = random.nextInt(100) + 1; //random number from 1-100
        
        Scanner in = new Scanner(System.in);
        System.out.println("I'm thinking of a number between 1 and 100 (including both)");
        System.out.println("Can you guess what it is?");
        System.out.println("Type a number: ");
        
        int guess = in.nextInt();
        
        if (guess > number){
            System.out.println("Too high");
        } else if (guess < number){
            System.out.println("Too low");
        } else {
            System.out.println("Correct");
            return;
        }
        
        System.out.print("Guess again: ");
        guess = in.nextInt();
        
        if (guess > number){
            System.out.println("Too high");
        } else if (guess < number){
            System.out.println("Too low");
        } else {
            System.out.println("Correct");
            return;
        }
        
        System.out.print("Last try: ");
        guess = in.nextInt();
        
        if (guess > number){
            System.out.println("Too high");
        } else if (guess < number){
            System.out.println("Too low");
        } else {
            System.out.println("Correct");
            return;
        }
        
        System.out.println("Your guess is: " + guess);
        System.out.println("The number I was thinking of is: " + number);
        
        System.out.println("You were off by: " + Math.abs(number - guess));
        
    }
}
