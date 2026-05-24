import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double balance = 1000;

        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");

        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.println("Balance: " + balance);
                break;

            case 2:
                System.out.print("Enter amount: ");
                balance += sc.nextDouble();
                System.out.println("Updated Balance: " + balance);
                break;

            case 3:
                System.out.print("Enter amount: ");
                balance -= sc.nextDouble();
                System.out.println("Updated Balance: " + balance);
                break;

            default:
                System.out.println("Invalid Choice");
        }sc.close();
    }
}