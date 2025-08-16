package Practice.Lab;

public class coin {
    public static void main(String[] args) {
        int coin[] = {2,1,5,3};
        int money = 5 ;

        int sum = 0 ;

        for (int i = 0 ; i <=coin.length-1 ; i++){

            for (int j = coin.length -1  ; j >=0 ; j++){

                for (int k =  i ; k <= j ; k++){
                    System.out.println(coin[k]);
                }
                System.out.print("");
            }
            System.out.println("");
        }

//        for (int i = 0 ; i < coin.length ; i++){
//            for (int j = i ; j < coin.length ; j++){
//
//                sum = coin[j] +sum ;
//                if (sum == money){
//                    System.out.println();
//                }
//            }
//
//        }

    }
}
