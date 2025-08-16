package Le.wedone.L19OOPs;

import java.util.Scanner;

public class constructors{

    constructors(){
       System.out.println("hi k haal h");
    }

    constructors(int x ){
        x = 10 ;
        System.out.println(x);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student d = new Student() ;
        Student s = new Student("Anand") ;
        Student f = new Student(s);
        System.out.println(f.name);

        System.out.println();
        System.out.println();
        System.out.println();




        constructors c3 = new constructors();
        constructors c2 = new constructors();

        System.out.println(c2);
        System.out.println(c3);


    }



}
 class Student{
    int roll ;
    String name = "Leo";

    Student(String name ){
        System.out.println("parameterized");
        System.out.println(this.name);
        this.name = name ;
        System.out.println( this.name);
        System.out.println();
    }

    Student(){
        System.out.println("non parameterized");
        System.out.println();
    }

    Student(Student s ){
        System.out.println("copy constructor");
        this.name = s.name ;
    }

}
