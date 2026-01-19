package ProgramPractice;
import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
        System.out.print("Enter base: ");
        int base = input.nextInt();
        System.out.print("Enter height: ");
        int height = input.nextInt();

        int area = (int) (0.5 * base*height);
        System.out.println("Area of triangle is: " +area);

    }
}
