package leet.weleet;

import java.util.Stack;

public class Le234palin {
    public static boolean isPalindrome(leet.problems.ListNode head) {

        leet.problems.ListNode compae = head ;

        Stack s = new Stack<>();

        while (head!=null){
            s.push(head.val);
            head = head.next;
        }

        int n = s.size()/2;
        while (!s.isEmpty() && n >0){
            n--;

            if ((int) s.pop() != compae.val){
                return false ;
            }
            compae = compae.next;

        }

        return true ;
    }
    public static void main(String[] args) {
        int[] a = {1,2,2,1};

        System.out.println(isPalindrome(leet.problems.ListNode.addarry(a)));
    }
}
