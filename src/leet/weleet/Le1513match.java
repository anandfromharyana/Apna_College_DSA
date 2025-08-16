package leet.weleet;

public class Le1513match {

        public static int numIdenticalPairs(int[] nums) {
            int count = 0;
            int[] freq = new int[101];

            for (int num : nums) {
                count += freq[num];
                freq[num]++;
            }

            return count;
        }

    public static void main(String[] args) {
            int x[] =   {1,3,4,3,}    ;
        System.out.println(numIdenticalPairs(x));
    }
}
