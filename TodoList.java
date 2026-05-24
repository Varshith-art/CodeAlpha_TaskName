import java.util.ArrayList;
import java.util.Scanner;

public class TodoList {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a task: ");
        String task = sc.nextLine();

        tasks.add(task);

        System.out.println("Your Tasks:");

        for(String t : tasks) {
            System.out.println("- " + t);
        }sc.close();
    }
}
