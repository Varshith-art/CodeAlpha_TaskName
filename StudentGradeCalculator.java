import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks for 3 subjects: ");

        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();

        int total = s1 + s2 + s3;
        double average = total / 3.0;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);

        if (average >= 90)
            System.out.println("Grade: A");

        else if (average >= 75)
            System.out.println("Grade: B");

        else
            System.out.println("Grade: C");
        sc.close();
    }
}