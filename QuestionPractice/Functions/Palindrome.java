package QuestionPractice.Functions;

import java.util.Scanner;

public class Palindrome {

    public static void Reverse(int num){
        int myNum = num;
        int rev = 0;
        while(num>0){
            int lastDigit = num % 10;
            rev = (rev*10) + lastDigit;
            num = num/10;
        }
        IsPalindrome(myNum,rev);
    }

    public static void IsPalindrome(int myNum,int rev){
        if(myNum == rev){
            System.out.println("The given number is palindrome.");
        }else{
              System.out.println("The given number is not a palindrome.");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        Reverse(num);
    }
}
