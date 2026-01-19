package ProgramPractice;
import java.util.Scanner;

public class Greatest {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double firstnum = input.nextDouble();
        System.out.print("Enter second number: ");
        double secondnum = input.nextDouble();
        System.out.print("Enter second number: ");
        double thirdnum = input.nextDouble();

        if(firstnum > secondnum && firstnum>thirdnum){
            System.out.println("First number is the greatest");
        }else if(secondnum>thirdnum){
            System.out.println("second number is greatest");
        }else{
            System.out.println("Third number is greatest");
        }
    }
}
