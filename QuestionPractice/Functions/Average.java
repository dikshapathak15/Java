package QuestionPractice.Functions;

import java.util.Scanner;

public class Average {

    public static int AverageNum(int a,int b,int c){
        int sum = (a + b + c);
        int avg = sum/3;
        return avg;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int avg = AverageNum(a, b, c);
        System.out.println("Average of the three number is: " + avg);
    }
}
