package Le.wedone.Lect10;

public class Break {
    public static void main(String[] args) {
        int a  = 1 ;

        for (int i = 1 ; i <50 ; i++){

            if(i == 25 ){
                System.out.println("found it");

            break;
            }

            System.out.println(i);
        }
    }
}
