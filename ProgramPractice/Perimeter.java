package ProgramPractice;
import java.util.Scanner;

public class Perimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double firstnum = input.nextDouble();
        System.out.print("Enter second number: ");
        double secondnum = input.nextDouble();
        System.out.print("Enter second number: ");
        double thirdnum = input.nextDouble();
        System.out.print("Enter second number: ");
        double fourthnum = input.nextDouble();

        double area = firstnum*secondnum*thirdnum*fourthnum;
        System.out.println("Area of perimeter is : "+area);

    }
}
