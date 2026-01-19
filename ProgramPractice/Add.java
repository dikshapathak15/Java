package ProgramPractice;
import java.util.Scanner;

public class Add {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int firstnum = input.nextInt();
        System.out.print("Enter second number: ");
        int secondnum = input.nextInt();
        int sum = firstnum + secondnum;
        System.out.println("Sum of the given number is: "+ sum);



    }
}
