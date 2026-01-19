package QuestionPractice.Functions;

import java.util.Scanner;

public class Even {

    public static boolean IsEven(int num) {
        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(IsEven(num)){
            System.out.println("Number is Even");
        }else{
            System.out.println("Number is Odd");
        }
    }
}
