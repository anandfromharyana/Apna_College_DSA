package leet.weleet;

public class Le1678 {
    public static String interpret(String command) {
         StringBuilder s =  new StringBuilder();
         int i = 0 ;
         while (i < command.length()){
             System.out.println(i);
             if(command.charAt(i) == 'G'){
                 s.append("G");
                 i++;
                 continue;
             }
             if (command.charAt(i) == '(' && command.charAt(i+1) == ')'  && i < command.length() - 1) {
                s.append("o");
                 i = i + 2 ;
                 continue;
             }
             if (command.charAt(i) == '(' && command.charAt(i+1) == 'a' && i < command.length()-2) {
                 s.append("al");
                 i = i + 4 ;
             }
         }

         return s.toString() ;
    }
    public static void main(String[] args) {
        String command = "GG()" ;
        System.out.println(interpret(command));
    }
}
