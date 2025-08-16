package As.Assi11;

    public class InvertedhalfnoPrimnd {
        public static void main(String[] args) {

            int a = 5 ;
            int b = a ;

            for (int i = 1 ; i <= b ; i++){
                for (int j = 1 ; j <=a ; j++ ){
                    System.out.print(j);
                }
                a--;
                System.out.println();
            }
        }
}
