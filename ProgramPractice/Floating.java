package ProgramPractice;
import java.util.Scanner;

public class Floating {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first  decimal number: ");
        double firstnum = input.nextDouble();
        System.out.print("Enter second  decimal number: ");
        double secondnum = input.nextDouble();

        double product = firstnum* secondnum;
        System.out.println("Product of two Floating number is: "+ product);
    }
}
