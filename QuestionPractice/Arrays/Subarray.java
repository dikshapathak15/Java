package QuestionPractice.Arrays;

public class Subarray {
    public static void subArray(int numbers[]) {
        int totalSubarray = 0;
        // outer loop
        for(int i = 0 ; i<numbers.length ; i++){
            int start = i;
            //inner loop
            for(int j= i ; j<numbers.length ; j++){
                int end = j;
                for( int k = start; k<=end ; k++ ){
                    System.out.print(numbers[k]+ " ");
                }
                 totalSubarray++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarray: " + totalSubarray);
    }

    public static void main(String[] args) {
        int numbers[] = { 2, 3, 4, 5, 6 };
        subArray(numbers);
    }
}
