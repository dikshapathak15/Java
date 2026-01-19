package ProgramPractice;
import java.util.Scanner;

public class Boolean {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name =input.nextLine();
        boolean isSeniorCitizen = false;
        boolean isAdult = false;

        if(isSeniorCitizen){
            System.out.println("Hello senior citizen "+ name);
        }else if(isAdult){
            System.out.println("Hello adult's " + name);
        }else{
            System.out.println("Hello Child" +name);
        }
    }
}
