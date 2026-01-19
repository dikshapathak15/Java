package QuestionPractice.Functions;

import java.util.Scanner;

public class SumDigits {

    public static void SumOfDigits(int num){
        int sum = 0;
        while(num>0){
            int lastDigit = num % 10 ;
            sum = sum + lastDigit ;
            num = num/10;
        }
        System.out.println("Sum of the digits of the number is: " + sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        SumOfDigits(num);
    }
}
