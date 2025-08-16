package Practice.Lab;
import  java.util.Arrays;
import java.util.Scanner;

public class Calories  {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        int[] calories = new int[n];
        for(int i=0; i < n; i++){
            calories[i] = in.nextInt();
        }
        Arrays.sort(calories);
        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans += ((long)calories[n-i-1])<<i;
        }
        System.out.println(ans);
    }
}
