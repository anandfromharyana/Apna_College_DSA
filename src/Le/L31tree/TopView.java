package Le.L31tree;

import Le.L30Binaytree.Node;
import Le.L30Binaytree.binarytree;

import java.util.*;

public class TopView {

    static class infoo {
        int hd;
        Node node;

        public infoo(int hd, Node node) {
            this.hd = hd;
            this.node = node;
        }
    }


    public static void topView(Node root) {

        Queue<infoo> q = new LinkedList<>();
        HashMap<Integer, Node> map = new HashMap<>();

        int min = 0;
        int max = 0;

        q.add(new infoo(0, root));
        q.add(null);

        while (!q.isEmpty()) {
            infoo curr = q.remove();
            if (curr == null) {

                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                if (!map.containsKey(curr.hd)) {
                    map.put(curr.hd, curr.node);
                }

                if (curr.node.left != null) {
                    q.add(new infoo(curr.hd - 1, curr.node.left));
                    min = Math.min(min, curr.hd - 1);
                }
                if (curr.node.right != null) {
                    q.add(new infoo(curr.hd + 1, curr.node.right));
                    max = Math.max(max, curr.hd + 1);
                }
            }


        }


        for (int i = min; i <= max; i++) {
            System.out.print(map.get(i).data + " ");
        }
    }




    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, 6, -1, -1, 7, -1, -1};

        Node root = binarytree.buildtree(nodes);
        //System.out.println(root.data);
        topView(root);


    }
}
