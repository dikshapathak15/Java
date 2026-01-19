package QuestionPractice.Arrays;

public class Kadanes {
    public static void kadanes(int num[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;

         for (int i = 0; i<num.length ; i++){
            currSum = currSum + num[i];
            if(currSum<0){
                currSum = 0;
            }
             maxSum = Math.max(currSum,maxSum);
         }
         System.out.println("our max sunArray is : "+ maxSum);
    }

    public static void main(String[] args) {
        int num[] = { 1, -2, 6, -1, 3 };
        kadanes(num);
    }
}
