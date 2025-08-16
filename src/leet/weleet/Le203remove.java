package leet.weleet;

public class Le203remove {
    public static leet.problems.ListNode removeElements(leet.problems.ListNode head, int val) {
        leet.problems.ListNode ll = new leet.problems.ListNode();
        leet.problems.ListNode dummy = ll ;

        while (head!=null){
            int a = head.val;
            head = head.next ;
            if (a != val){
                ll.next = new leet.problems.ListNode();
                ll = ll.next;
                ll.val = a ;
            }
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        int arr[] = {1,2,6,3,4,5,6} , val = 6 ;
        leet.problems.ListNode.prin(removeElements(leet.problems.ListNode.addarry(arr),val));
    }
}
