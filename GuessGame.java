import java.util.Random;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int number = random.nextInt(10) + 1;

        System.out.print("Guess a number between 1 and 10: ");
        int guess = sc.nextInt();

        if (guess == number)
            System.out.println("Correct Guess!");
        else
            System.out.println("Wrong! Number was " + number);
        sc.close();
    }
}