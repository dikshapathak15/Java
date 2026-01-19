package ProgramPractice;
import java.util.Scanner;

public class Compund {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter principle amount: ");
        double principle  = input.nextDouble();
        System.out.print("Enter rate: ");
        double rate = input.nextDouble();
        System.out.print("Enter time: ");
        double time = input.nextDouble();

        double compoundInterest= principle* Math.pow((1+rate/100), time);
        System.out.println("Your Compund Interest is: " + compoundInterest);
    }
}
