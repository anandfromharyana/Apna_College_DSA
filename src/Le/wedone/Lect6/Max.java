package Le.wedone.Lect6;

public class Max {
    public static void main(String[] args) {

        int a = 16;
        int b = 41;
        int c = 41;

        System.out.println(" the greater no is : ");

        if (a > b) {
            if (a > c) {
                System.out.println(a);
            } else {
                System.out.println(c);
            }
        } else if  (b > a) {
            if (b > c) {
                System.out.println(b);
            } else {
                System.out.println(c);
            }

        }
    }
}
