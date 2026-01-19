package QuestionPractice.Variables;

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the first number:");
        int a = input.nextInt();
        System.out.print("Enter the second number:");
        int b = input.nextInt();
        System.out.print("Enter the third number:");
        int c = input.nextInt();
        float average = (float)(a+b+c)/3;
        System.out.println("Average of these number is: " + average);
    }
}
