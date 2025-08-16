package As.A16twoD;
// Question 2 :Print out the sum of the numbers in the second row of the “nums” array.
// Example :Input - int[][] nums = { {1,4,9},{11,4,3},{2,2,3} };
// Output - 18

public class Sum {
    public static void main(String[] args) {
        int [][] num = { {1,4,9},{11,4,3},{2,2,3} };

        int sum = 0 ;
        int targetrow = 2;   // fucking question kabhi row 0 se start hota kabhi nhi wtf!

        for (int i = 0 ; i <num.length ; i++){

            if (i == targetrow -1 ){
                for (int j = 0 ; j <num[0].length ; j++){
                    sum = sum + num[i][j];

                }
            }

        }

        System.out.println("The Sum of "+targetrow+ " is : "+ sum);


    }
}
