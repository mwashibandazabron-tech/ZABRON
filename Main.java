import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter marks for Subject 1: ");
        int sub1 = input.nextInt();

        System.out.print("Enter marks for Subject 2: ");
        int sub2 = input.nextInt();

        System.out.print("Enter marks for Subject 3: ");
        int sub3 = input.nextInt();

        int total = sub1 + sub2 + sub3;
        double average = total / 3.0;

        String grade;

        if (average >= 80) {
            grade = "A";
        } else if (average >= 60) {
            grade = "B";
        } else if (average >= 50) {
            grade = "C";
        } else {
            grade = "F";
        }

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}