package leet.problems;

  public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }


    public static void prin(ListNode ll){

        System.out.println();
        while (ll!=null){
            System.out.print(ll.val+" ");
            ll = ll.next;
        }

    }
    public static ListNode addarry(int[] arr ){
        ListNode x = new ListNode() ;
        ListNode  xd = x  ;

        for (int i = 0 ; i <arr.length ;i++){
            x.next = new ListNode();
            x = x.next;
            x.val  = arr[i];
        }
        return xd.next ;
    }
}
