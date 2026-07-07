import java.util.*;

public class RandomNumber {

    public static void main(String[] args){
       Scanner sc=new Scanner(System.in);
       int userGuess=0;
       char playAgain;
        int attempts;
       do {
           int number = (int) (Math.random() * 100)+1;
           attempts = 0;
           do {
               System.out.println("Enter your guess(1 - 100):");
               if(sc.hasNextInt()) {
                   userGuess = sc.nextInt();
                   attempts++;
                   if (number == userGuess) {
                       System.out.println("\uD83C\uDF89 Congratulations!");
                       System.out.println("you guessed the correct number.");
                       System.out.println("Attempts : " + attempts);
                       break;
                   } else if (userGuess > number) {
                       System.out.println("Too high! TRY AGAIN");
                   } else {
                       System.out.println("Too low! TRY AGAIN");
                   }
               }
               else{
                   System.out.println("Invalid input!");
                   sc.next();
                   continue;
               }
           } while (userGuess >= 0);
           System.out.println("The secret number was...");
           System.out.println(number);
           System.out.println("Do you play again(Y/N):");
           playAgain = sc.next().charAt(0);
       }while(playAgain == 'y' || playAgain=='Y');

       System.out.println("Thanks for playing!\uD83D\uDE0A");
       sc.close();
    }
}
