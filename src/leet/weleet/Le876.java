package leet.weleet;

public class Le876  {

    public static leet.problems.ListNode middleNode(leet.problems.ListNode head) {
        leet.problems.ListNode slow  = head ;
        leet.problems.ListNode fast  = head ;

        while (fast!= null ){

            if (fast.next == null){
                return slow;
             }
            if (fast.next.next ==null){
                return slow ;
            }
            slow = slow.next;
            fast = fast.next.next;

        }

        return slow ;
    }
    public static void main(String[] args) {

        int a[] = {1,2,3,4,5};

        leet.problems.ListNode x = new leet.problems.ListNode() ;
        leet.problems.ListNode xd = x  ;

        for (int i = 0 ; i <a.length ;i++){
            x.next = new leet.problems.ListNode();
            x = x.next;
            x.val  = a[i];
        }



        leet.problems.ListNode.prin(middleNode(xd.next));



    }
}
