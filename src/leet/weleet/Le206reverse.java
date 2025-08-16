package leet.weleet;

import java.util.Stack;

public class Le206reverse {

    public static leet.problems.ListNode reverseList(leet.problems.ListNode head) {
        leet.problems.ListNode ans = new leet.problems.ListNode();
        leet.problems.ListNode dummy = ans ;

        Stack s = new Stack<>();

        while (head!=null){
            s.push(head.val);
            head = head.next;
        }

        while (!s.isEmpty()){
            ans.next = new leet.problems.ListNode();
            ans = ans.next;
            ans.val = (int) s.pop();
        }

        return dummy.next ;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        leet.problems.ListNode.prin(reverseList(leet.problems.ListNode.addarry(arr)));
    }
}
