package ProgramPractice;
import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter principle amount: ");
        double principle  = input.nextDouble();
        System.out.print("Enter rate: ");
        double rate = input.nextDouble();
        System.out.print("Enter time: ");
        double time = input.nextDouble();

        double simpleinterest= (principle*rate*time)/100;
        System.out.println("Your simple interest is: " + simpleinterest);

    }
}
