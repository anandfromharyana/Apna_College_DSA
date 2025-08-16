package Le.wedone.L14Arrays;

import java.util.Scanner;

// time complexity is O(n)
//  time ↔ n

public class Linear {

    public static int search(int number [] , int key){

        for (int i = 0 ; i  < number.length ; i++){
            if (number[i] == key){
                return i;
            }
        }

        return -1 ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks[] = {65,67,56,65,90,70,};
        int key = sc.nextInt() ;

        int index =  search(marks,key);

        if (index == -1 ){
            System.out.println(" Key not Found ");
        }else {
            System.out.println("your key is found at index : " + index);
        }
    }
}














//
//
///*
//
//
//{
//
//    public static int search(int number [] , int key){
//
//        for (int i = 0 ; i < number.length ; i++){
//            if (number[i] == key){
//                return i;
//            }
//        }
//
//        return -1 ;
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        int marks[] = {65,67,56,65,90,70,};
//        int key = sc.nextInt() ;
//
//        int index =  search(marks,key);
//
//        if (index == -1 ){
//            System.out.println(" Key not Found ");
//        }else {
//            System.out.println("your key is found at index : " + index);
//        }
//    }
//}
///*
