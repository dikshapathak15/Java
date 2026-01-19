package ProgramPractice;
import java.util.Scanner;

public class Fahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in fahrenheit: ");
        double fah = input.nextDouble();

        double celsius= (fah - 32)*5/9;
        System.out.println("Temperature in celcius is: "+ celsius);


    }
}
