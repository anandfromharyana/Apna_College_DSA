package leet.weleet;

public class Le2566remap {
    public static int minMaxDifference(int num) {

        int ans = 0 ;

        String m = Integer.toString(num);
        int i = 0 ;
        char x = ' ' ;
        while ( i < m.length() && m.charAt(i)!=9 ){
            x = m.charAt(i);
            i++;
        }

        m = m.replace(x,'9');
        int max = Integer.parseInt(m);
      //  System.out.println(max);

        String n = Integer.toString(num);
        n = n.replace(n.charAt(0),'0');
        int min = Integer.parseInt(n);
     //   System.out.println(min);


        ans = max - min ;
        return ans ;
    }

    public static void main(String[] args) {
        System.out.println(minMaxDifference(90));
    }
}
