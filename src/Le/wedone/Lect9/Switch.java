package Le.wedone.Lect9;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" press key in in small alphabets ");
        char s = sc.next().charAt(0);
         switch (s){
             case 'm' :
                 System.out.println(" m for mazen");
                 break;
             case 'a':
                 System.out.println(" a for anand");
                 break;
             case 'p' :
                 System.out.println("p for palak ");
                 break;
             default:
                 System.out.println(" kuch acha sa letter dba");


                 }





         }
    }

