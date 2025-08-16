package leet.weleet;

import java.util.Arrays;

public class Le2037moves {
    public static int minMovesToSeat(int[] seats, int[] students) {
         int moves = 0 ;

        Arrays.sort(seats);
        Arrays.sort(students);

        for (int i = 0 ; i < seats.length;i++ ){
            
            if (seats [i] != students[i]){
                moves = moves + Math.abs(seats[i]-students[i]) ;
            }


        }


         return moves;
    }

    public static void main(String[] args) {
        int [] seats = {3, 1, 5}, students = {2, 7, 4};

        System.out.println(minMovesToSeat(seats,students));

    }
}
