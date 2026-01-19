package QuestionPractice.Loops;

import java.util.Scanner;

public class OddEvenSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num;
        int choice;
        int evenSum = 0;
        int oddSum = 0;

        do {
            System.out.print("Enter the number: ");
            num = input.nextInt();

            if (num % 2 == 0) {
                evenSum += num;
            } else {
                oddSum += num;
            }

            System.out.println("Do ypu want to continue? Press 1 yes or 0 for no.");
            choice = input.nextInt();
        } while (choice == 1);

        System.out.println("Sum of the even numbers: " + evenSum);
        System.out.println("Sum of the odd numbers: " + oddSum);
    }
}
