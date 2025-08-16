package As.A14Aray;

import java.util.Arrays;

public class triplets {

    public static void Triplets(int num[]) {

        int tri[] = Arrays.copyOf(num, num.length);

        int l = tri.length - 1;

        for (int i = 0; i <= l; i++) {   // -3 ?

            int a = num[i];
            for (int j = i; j <= l; j++) {       // -2 ?
                if (j == i) {
                    continue;
                }
                int b = num[j];
                for (int k = j; k <= l; k++) {

                    if (k == j) {
                        continue;

                   }

                    int c = num[k] ;


                    if (a+b+c==0){

                       // if (tri[i] + tri[j] + tri[k] == 0) {       // duplicacy bhi remove krni h
                            // System.out.println("yes");

//                        if((num[i]==b|| num[i] == c ) && (num[k]== a || num[k] == b  )&& (num[j] == c || num[j]== a )){
//                            continue;
//                        }


                         //   System.out.println(tri[i] + " " + tri[j] + " " + tri[k]);
                        int ner[] = {a,b,c} ;
                        if ((ner[0]!= b || ner[0] != c) && (ner[1] !=c && ner[1] != a) && (ner[2] != a || ner[2] != b)){

                            continue;
                         }


                        System.out.println(tri[i] + " " + tri[j] + " " + tri[k]);
                        //     System.out.println(a + " " + b + " " + c);

                         }

                    }


                }


            }

        }



    public static void main(String[] args) {
        //  int num[] = {1,2,3,4,5,6} ;
        int num[] = {-1,0,1,2,-1,-2 };

     //   int num[] = {0} ;
        Triplets(num);
    }
}






//                            if (
//                                   a == num[i] ||
//                                   a == num[j] ||
//                                   a == num[k]
//
//                                           &&
//
//                                           b == num[i]  ||
//                                           b == num[j]  ||
//                                           b == num[k]
//
//                                                   &&
//                                                   c == num[i] ||
//                                                   c == num[j] ||
//                                                   c == num[k]
//
//                            ){
//                                continue;
//                            }
