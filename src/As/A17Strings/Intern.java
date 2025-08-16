package As.A17Strings;

public class Intern {
    public static void main(String[] args) {
        String str1 = "Anand Verma" ;
        String str2 = "Anand Verma" ;
        String str3 = new String("Anand Verma");
        String str4 = str3.intern() ;

        // in  inter() we create new string and copy the object string in it like str3 in str4

        System.out.println (  str1 == str2 );
        System.out.println(   str2 == str3 );
        System.out.println(  str3 == str4 );
        System.out.println(  str1 == str4 );

    }
}
