package leet.weleet;

public class Le38countAndsay {
    public static String countAndSay(int n) {
         String s = "1";

         for (int i = 1; i < n; i++) {
            String temp = "";
            char c = s.charAt(0);
            int count = 0;

            // Process the entire string
            for (int j = 0; j < s.length(); j++) {
                if (c == s.charAt(j)) {
                    count++;
                } else {
                    temp = temp + count + c; // Append the count and character
                    c = s.charAt(j);          // Move to the new character
                    count = 1;                // Reset count for the new character
                }
            }
            // Append the last group after the loop ends
            temp = temp + count + c;
            s = temp; // Update s for the next iteration
        }

        return s;
    }

    public static void main(String[] args) {
        System.out.println(countAndSay(4)); // Should print "1211"
    }
}