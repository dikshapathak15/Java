package QuestionPractice.Variables;

import java.util.Scanner;

public class Items {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the cost of the pencil: ");
        float pencilCost = input.nextFloat();
        System.out.print("Enter the cost of the pen: ");
        float penCost = input.nextFloat();
        System.out.print("Enter the cost of the eraser: ");
        float eraserCost = input.nextFloat();
        float cost = (pencilCost + penCost + eraserCost);
        double gst = cost * 0.18;
        double totalCost = cost + gst;
        System.out.println("Total Cost of the items is : " + totalCost);
    }
}
