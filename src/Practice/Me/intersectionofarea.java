package Practice.Me;
import java.util.*;

public class intersectionofarea {

    public static double areaintersection(double x1 , double y1 , double r1 , double x2 , double y2 , double r2){
        double area = Math.PI ;

        double disbtn = Math.max(x1,x2) - Math.min(x1,x2) ;

        if (disbtn == r1+r2){
            area = 0.01 ;
            // the circles just meets only ine point and does not create any intersection area
        }else if (disbtn > r1 + r2){
            area = 1 ;
            // the circles don't intersect
        }else {

        }



        return  area  ;
    }


    public static void main(String[] args) {
        double x1 = 1 ;
        double y1 = 2 ;
        double r1 = 3 ;

        double x2 = -3 ;
        double y2 = 2 ;
        double r2 = 2 ;
        double area = areaintersection(x1,y1,r1,x2,y2,r2);
        System.out.println(area);

    }
}
