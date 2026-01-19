package ProgramPractice;
import java.util.Scanner;

public class NumberIdentification {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number you want to identify: ");
        int a = input.nextInt(); 

        if(a==0){
            System.out.println("The given number is zero");
        }else if(a<0){
            System.out.println("The given number is negative");
        }else{
            System.out.println("The given number is positive");
        }


    }
}
