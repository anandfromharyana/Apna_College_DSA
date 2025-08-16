package Le.wedone.L19OOPs;
import java.util.Scanner;

public class sttic {

    public static void main(String[] args) {

        Scanner  sc = new Scanner(System.in);
       String strt =  sc.nextLine();
        sc.close();
        System.out.println(strt);

        stdent s1 = new stdent() ;
        s1.school = "tagore " ;

        System.out.println(s1.school);

        stdent s2 = new stdent() ;

        System.out.println(s2.school);

    }
}
  class stdent {
    int rollno ;
       static String school  ;

}

