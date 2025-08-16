package leet.weleet;

public class Le21mergeSortedlist {

    public static leet.problems.ListNode mergeTwoLists(leet.problems.ListNode list1, leet.problems.ListNode list2) {

        if (list1 == null) return list2;
        if (list2 == null) return list1 ;

        leet.problems.ListNode dummy = new leet.problems.ListNode();
        leet.problems.ListNode ans = dummy;

        while (list1 != null && list2!=null){

            int a = list1.val;
            int b = list2.val;

            dummy.next = new leet.problems.ListNode();
            dummy =  dummy.next ;

            if (a <  b ){
                dummy.val = a ;
                list1 = list1.next;
            }else {
                dummy.val = b ;
                list2 = list2.next;
            }

            if (list1!= null){
                dummy.next = list1;
            }else {
                dummy.next = list2;
            }

        }

        return ans.next ;
    }


    public static void main(String[] args) {

        int b [] = {1,3,4};
        int a[] = {1,2,4};

        leet.problems.ListNode x = new leet.problems.ListNode() ;
        leet.problems.ListNode xd = x  ;

        for (int i = 0 ; i <a.length ;i++){
           x.next = new leet.problems.ListNode();
           x = x.next;
           x.val  = a[i];
         }



        leet.problems.ListNode y = new leet.problems.ListNode() ;
        leet.problems.ListNode yd = y  ;

        for (int i = 0 ; i <b.length ;i++){
           y.next = new leet.problems.ListNode();
           y = y.next;
           y.val  = b[i];
         }
        prin(xd.next);
        System.out.println();
        prin(yd.next);
        System.out.println();

        prin(mergeTwoLists(xd.next,yd.next));

    }

    public static void prin(leet.problems.ListNode ll){

        while (ll!=null){
            System.out.println(ll.val);
            ll = ll.next;
        }

    }
}
