package QuestionPractice.Arrays;

public class Pairs {
    public static void pairs(int numbers[]) {
        int totalPairs = 0;
        // outer loop
        for (int i = 0; i < numbers.length; i++) {
            int curr = numbers[i];
            //inner loop
            for(int j= i+1 ; j<numbers.length ; j++){
                System.out.print("(" + curr + ","+  numbers[j] + ")" + " ");
                totalPairs++;
            }
            System.out.println();
        }
        System.out.println("Total pairs are: " + totalPairs);
    }

    public static void main(String[] args) {
        int numbers[] = { 2, 3, 4, 5, 6 };
        pairs(numbers);
    }
}
