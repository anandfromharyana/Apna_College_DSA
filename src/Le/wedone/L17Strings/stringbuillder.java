package Le.wedone.L17Strings;

public class stringbuillder {
    public static void main(String[] args) {

        StringBuilder ob = new StringBuilder("An545and");
        //String av = "Anand" ;

        ob.toString();
        System.out.println(ob);
        System.out.println();

        for (char ch = 'a' ; ch <= 'z' ; ch++){
           //  av = av+ ch ;
             ob.append(ch);
              //System.out.print(ch);
        }
       // System.out.println(av);
        System.out.println(ob);

     }
}
  // String and String builder are the same 