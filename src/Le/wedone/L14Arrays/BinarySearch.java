package Le.wedone.L14Arrays;

// it should be in the accending order or decending order


// time complexity is O(log n )

public class BinarySearch {
    public static int binarys(int aray[] , int key){
        int start = 0 ;
        int end = aray.length - 1;

        while (start<= end){
            int mid = (start + end ) / 2 ;

            if(aray [mid] == key){
                return mid ;

            } else if (aray[mid] < key) {
                start = mid + 1;
            }else {
                end = mid -1 ;
            }
        }
        return -1 ;
    }

    public static void main(String[] args) {
        int list[] = {1,2,3,4,5,6,7,8,9,10};
        int key = 5 ;

       int index =  binarys(list,key);

       if (index > -1 ){
           System.out.println("your number is at index : " + index);
       }else {
           System.out.println(" NOT FOUND");
       }

    }

}
