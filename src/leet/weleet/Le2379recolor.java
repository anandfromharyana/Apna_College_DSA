package leet.weleet;

public class Le2379recolor {

    public static int minimumRecolors(String blocks, int k) {

        String str = "";
        for (int i = 0 ; i < k ; i ++){
            str = str+"B";
        }if (blocks.contains(str)) return 0;


        
        int min = blocks.length() ;

        for (int i = 0 ; i <= blocks.length()-k;i++){

            int temp = 0 ;
            for (int j = i ; j < k+i ; j++){

//                System.out.print(blocks.charAt(j));
                if (blocks.charAt(j) == 'W'){
                    temp++;
                }

            }System.out.println();
            min = Math.min(min,temp);

        }


        return min ;
    }
    public static void main(String[] args) {

        String blocks = "BWWWBB";
        int k = 6 ;
//
//        String blocks = "WBBWWBBWBW";
//        int k =  7;

        System.out.println(minimumRecolors(blocks,k));
    }
}
