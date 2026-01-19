package QuestionPractice.ConditionalState;

import java.util.Scanner;

public class PosandNeg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        if(a<0){
            System.out.println("Number is negative");
        }else if(a==0){
            System.out.println("Number is zero");
        }else{
            System.out.println("Number is positive");
        }
    }
}
