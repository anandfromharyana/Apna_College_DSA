package leet.weleet;

public class Le2011 {

    public static int finalValueAfterOperations(String[] operations) {

        int s = 0 ;

        for (int i = 0 ; i <operations.length ; i++){
            if (operations[i].equals("X++") ){
                s++;
            }if (operations[i].equals("++X")){
                ++s;
            }if (operations[i].equals("--X")){
                --s;
            }if (operations[i].equals("X--")){
                s--;
            }
        }

        return s ;
    }
    public static void main(String[] args) {

//        String str[] = {"--X","X++","X++"};
        String str[] = {"++X","++X","X++"};
        System.out.println(finalValueAfterOperations(str));
    }
}
