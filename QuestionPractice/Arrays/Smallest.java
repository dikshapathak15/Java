package QuestionPractice.Arrays;

public class Smallest {
    public static int getSmallest(int numbers[]) {
        int smallest = Integer.MAX_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (smallest > numbers[i]) {
                smallest = numbers[i];
            }
        }
        return smallest;
    }

    public static void main(String[] args) {
        int numbers[] = { 2, 1, 10, 8, 4 };

        System.out.println("The smallest number among these is: " + getSmallest(numbers));
    }
}
