package leet.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class contest457 {

    public static List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {


        List<String> ans = new ArrayList<>();


        List<String> electro = new ArrayList<>();
        List<String> groc = new ArrayList<>();
        List<String> pharma = new ArrayList<>();
        List<String> restro = new ArrayList<>();

        for (int i = 0; i < isActive.length; i++) {
            if (isActive[i]) {


                if (code[i].equals("")){
                    continue;
                }
                if (!correctcoupn(code[i])){
                    continue;
                }


                if (businessLine[i].equals("electronics")) {
                    electro.add(code[i]);
                } else if (businessLine[i].equals("grocery")) {
                    groc.add(code[i]);
                } else if (businessLine[i].equals("pharmacy")) {
                    pharma.add(code[i]);
                } else if (businessLine[i].equals("restaurant")) {
                    restro.add(code[i]);
                }

            }
        }

        if (!electro.isEmpty()) {
            Collections.sort(electro);
            ans.addAll(electro);

        }


        if (!groc.isEmpty()) {
            Collections.sort(groc);
            ans.addAll(groc);
        }
        if (!pharma.isEmpty()) {
            Collections.sort(pharma);
            ans.addAll(pharma);
        }
        if (!restro.isEmpty()) {
            Collections.sort(restro);
            ans.addAll(restro);
        }


        return ans;

    }
    
    public static boolean correctcoupn(String string  ){

        for (int i = 0; i <string.length() ; i++) {
            
            char c = string.charAt(i);
            
            if (c >= 'a' && c <= 'z'){
                
            } else if (c >='A' && c <= 'Z') {
                
            } else if (c >= '0' && c<='9') {
                
            }else if (c == '_'){

            }else {
                return false ;
            }

        }
        
        
        return true ;
    }

    public static void main(String[] args) {
        String code[] = {"GROCERY15","ELECTRONICS_50","DISCOUNT10"};
        String businessLine[] = {"grocery","electronics","invalid"};
        boolean isActive[] = {false,true,true};

        System.out.println(validateCoupons(code, businessLine, isActive));

    }
}
