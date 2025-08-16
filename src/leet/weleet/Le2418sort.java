package leet.weleet;
// You are given an array of strings names, and an array heights that consists of distinct positive integers. Both arrays are of length n.
//
//For each index i, names[i] and heights[i] denote the name and height of the ith person.
//
//Return names sorted in descending order by the people's heights.
public class Le2418sort {
    public static void main(String[] args) {

        int heights[] = {180, 165, 170};
        String names[] = {"Mary", "John", "Emma"};


        for (int i = 0; i <= heights.length - 1; i++) {

            for (int j = 0; j <= heights.length - 1; j++) {
                if (heights[i] >= heights[j]) {
                    int tempi = heights[i];
                    heights[i] = heights[j];
                    heights[j] = tempi;

                    String tempsi = names[i];
                    String tempsj = names[j];

                    names[j] = tempsi;
                    names[i] = tempsj;

                }
            }
        }
        System.out.println(names[0]+" : "+heights[0] );
        System.out.println(names[1]+" : "+heights[1] );

        System.out.println(names[2]+" : "+heights[2] );

    }
}
// may be done with another time complexity algo.......
