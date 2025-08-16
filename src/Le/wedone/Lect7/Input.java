package Le.wedone.Lect7;
import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("line");
        String name = sc.nextLine();

        System.out.println(" word ");
        String nam = sc.next();


        System.out.println("bollean");
        boolean a = sc.nextBoolean();

        System.out.println("short");
        short b = sc.nextShort();

        System.out.println("long");
        long c = sc.nextLong();

        System.out.println("double");
        double d = sc.nextDouble();

        System.out.println(nam);
        System.out.println(name);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);

        System.out.println(b+c);

    }
}
