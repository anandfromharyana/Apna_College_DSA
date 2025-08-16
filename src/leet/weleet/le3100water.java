package leet.weleet;

public class le3100water {

    public static int maxBottlesDrunk(int numBottles, int numExchange) {

        int maxbottledrink = 0 ;
        int fullbottle = numBottles ;
        int empty = 0 ;

       // System.out.println(fullbottle + " " + empty + " "+ numExchange + " " + maxbottledrink);

        maxbottledrink = fullbottle ;
        empty = fullbottle ;
        fullbottle = 0 ;


        while (empty >= numExchange  ){

            // exchange
            fullbottle++;
            empty = empty - numExchange ;
            numExchange++;

            if (numExchange > empty){  // drink
                 maxbottledrink = maxbottledrink + fullbottle ;
                empty = empty +fullbottle ;
                fullbottle = 0 ;
            }


           // System.out.println(fullbottle + " " + empty + " "+ numExchange + " " + maxbottledrink);


        }

         return maxbottledrink;
    }






    public static void main(String[] args) {
        System.out.println(maxBottlesDrunk(33,6));
    }
}
