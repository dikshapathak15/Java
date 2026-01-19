package ProgramPractice;
import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int firstnum = input.nextInt();
        System.out.print("Enter second number: ");
        int secondnum = input.nextInt();


        int add = firstnum+ secondnum;
        int sub = firstnum- secondnum;
        int mul = firstnum* secondnum;
        int div = firstnum/ secondnum;
        int mod = firstnum%secondnum;


        System.out.println("Addition is: "+ add);
        System.out.println("Subtraction is: "+ sub);
        System.out.println("Multiplication is: "+ mul);
        System.out.println("Division is: "+ div);
        System.out.println("Modulus is: "+ mod);
    }
}
