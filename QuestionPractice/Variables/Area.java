package QuestionPractice.Variables;

import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the side of square:");
        float side = input.nextFloat();
        float area = side*side;
        System.out.println("Area of square is: " + area);

    }
}
