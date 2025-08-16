package As.A17Strings;

// Determine if 2 Strings are anagrams of each other.
//What are anagrams?
//If two strings contain the same characters but in a different order, they can be said to be
//anagrams. Consider race and care. In this case, race's characters can be formed into a study,
//or care's characters can be formed into race. Below is a java program to check if two strings
//are anagrams or not.

public class Anangrams {

    public static void anagrams(String str11 , String str22){
        int count = 0 ;

        StringBuilder str1 = new StringBuilder(str11);
        StringBuilder str2 = new StringBuilder(str22);
        StringBuilder strc = new StringBuilder(str22);
        int l1 = str1.length()-1 ;
        int l2 = str2.length()-1 ;

        for (int i = 0 ; i <= l1 ; i++){
            if (l1==l2){
                 for (int j = 0  ; j <= l2 ; j++){
                     if (str1.charAt(i) == str2.charAt(j)){
                           str2.setCharAt(j,'~');
                         //System.out.println(count);
                         count++;
                     }
                }


            }
        }

        if (count == l2+1){
            System.out.println("Strigs are the anagrams ");
        }
    }


    public static void main(String[] args) {
        String str1 = "racea" ;
        String str2 = "carea" ;

        anagrams(str1,str2);
    }
}

// i think their might be the some best soultions