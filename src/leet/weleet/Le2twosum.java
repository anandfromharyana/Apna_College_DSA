package leet.weleet;

public class Le2twosum {



    public static leet.problems.ListNode addTwoNumbers(leet.problems.ListNode l1, leet.problems.ListNode l2) {

        leet.problems.ListNode ans = new leet.problems.ListNode();
        leet.problems.ListNode dummy = ans;

        int carry = 0 ;
        while (l1!=null && l2 !=null) {
            int x = l1.val;
            int y = l2.val;
            int sum = x + y + carry;

            ans.next = new leet.problems.ListNode();
            ans = ans.next;
            if (sum < 10) {
                ans.val = sum;
                carry = 0;
            } else {
                ans.val = sum % 10;
                carry = sum / 10;
            }

            l1 = l1.next;
            l2 = l2.next;
        }

        if (l1 == null){

            while (l2!=null){
                int x = l2.val ;
                int sum = x + carry ;
                ans.next = new leet.problems.ListNode();
                ans = ans.next;
                if (sum < 10) {
                    ans.val = sum;
                    carry = 0;
                } else {
                    ans.val = sum % 10;
                    carry = sum / 10;
                }
                l2 = l2.next ;
            }

        }

        if (l2 == null){
            while (l1!=null){
                int x = l1.val ;
                int sum = x + carry ;
                ans.next = new leet.problems.ListNode();
                ans = ans.next;
                if (sum < 10) {
                    ans.val = sum;
                    carry = 0;
                } else {
                    ans.val = sum % 10;
                    carry = sum / 10;
                }
                l1 = l1.next ;
            }
        }
        if (carry==1 ){
            ans.next = new leet.problems.ListNode(carry);
        }



        return dummy.next;
    }

    public static void main(String[] args) {
//       int[] l1 = {5,6,4}, l2 = {1,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,1};
       int[] l1 = {9,9,9,9,9,9,9}, l2 = {9,9,9,9};

        System.out.println();
        leet.problems.ListNode.prin(addTwoNumbers(leet.problems.ListNode.addarry(l1), leet.problems.ListNode.addarry(l2)));
    }

}




//
//ListNode ans = new ListNode();
//ListNode dummy = ans ;
//ArrayList<Integer> a = new ArrayList<>();
//        while (l1!=null){
//        a.add(l1.val);
//l1 = l1.next ;
//        }
//
//ArrayList<Integer> b = new ArrayList<>();
//        while (l2!=null){
//        b.add(l2.val);
//l2 = l2.next ;
//        }
//
//
//long x = 0 ;
//        for (int i = a.size()-1 ; i >= 0 ; i --){
//x = a.get(i)+x*10;
//        }
//
//long y = 0 ;
//        for (int i = b.size()-1 ; i >= 0 ; i --){
//y = b.get(i)+y*10;
//        }
//
//long n = x+y ;
//        System.out.println(x);
//        System.out.println(y);
//        System.out.println(n);
//        if (n == 0 ){
//        return new ListNode();
//        }
//
//
//                System.out.println();
//        System.out.println();
//        System.out.println();
//
//        while (n>0){
//ans.next = new ListNode();
//ans = ans.next;
//long t = n % 10 ;
//ans.val = (int) t ;
//n = n / 10 ;
//        System.out.println(t);
//        }
//
//
//
//                return dummy.next ;

























//
//Stack<Integer> a = new Stack<>();
//Stack<Integer> b = new Stack<>();
//
//ListNode tl1 = l1;
//ListNode tl2 = l2 ;
//
//
//        while (tl1!=null){
//        a.add(tl1.val);
//tl1 = tl1.next;
//        }
//                while (tl2 != null  ){
//        b.add(tl2.val);
//tl2 = tl2.next;
//        }
//
//ListNode ans = new ListNode();
//ListNode dummy = ans ;
//
//int carry = 0 ;
//
//        while (!a.isEmpty() && !b.isEmpty()){
//int x = a.pop();
//int y = b.pop();
//            System.out.println(x+" "+y + " ");
//
//int sum = x + y + carry;
//
//ans.next = new ListNode();
//ans = ans.next;
//            if (sum < 10){
//ans.val = sum ;
//carry = 0 ;
//        }else {
//ans.val = sum%10;
//carry = sum/10;
//        }
////            System.out.print(carry +" "+ans.val+" ");
//
//        }
//
//        System.out.println();
//        return dummy.next;