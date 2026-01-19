package QuestionPractice.Arrays;

public class IncreaseByOne {

    public static void update(int num[]){
        //increases by one
        for(int i=0; i<num.length; i++){
            num[i] = num[i] + 1;
        }
    }

    public static void main(String[] args) {
        int num[] = {1,2,3,4,5};
        update(num);

        //traversing and printing arrays
         for(int i=0; i<num.length; i++){
            System.out.print(num[i] + " ");
        }
    }
}
