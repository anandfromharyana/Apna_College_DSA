package Le.L30Binaytree;

import java.util.LinkedList;
import java.util.Queue;

public class TreeBinary {


    public static void preorder(Node root) { // o(n)
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");

        preorder(root.left);
        preorder(root.right);

    }

    public static void inorder(Node root) {

        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void postorder(Node root) {
        if (root == null) {
            return;
        }

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");

    }

    public static void levelorder(Node root) {
        if (root == null) {
            return;
        }

        Queue<Node> q = new LinkedList<>();

        q.add(root);
        q.add(null);

        while (!q.isEmpty()) {
            Node currnode = q.remove();

            if (currnode == null) {
                System.out.println();
                if (q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                System.out.print(currnode.data + " ");
                if (currnode.left != null) {
                    q.add(currnode.left);
                }
                if (currnode.right != null) {
                    q.add(currnode.right);
                }
            }
        }

    }

    public static int heght(Node root) {
        if (root == null) {
            return 0;
        }

        int left = heght(root.left);
        int rigt = heght(root.right);

        return Math.max(left, rigt) + 1;
    }

    public static int sum(Node root) {

        if (root == null) {
            return 0;
        }

        int left = sum(root.left);
        int right = sum(root.right);

        return left + right + root.data;
    }

    public static int nodecount(Node root) {
        if (root == null) {
            return 0;
        }

        int right = nodecount(root.right);
        int left = nodecount(root.left);

        return right + left + 1;
    }


    public static void main(String[] args) {

//          1
//         / \
//        2   3
//       / \  / \
//      4   5 6  7


        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, 6, -1, -1, 7,-1, -1 };

        binarytree tree = new binarytree();
        Node root = tree.buildtree(nodes);

        System.out.print("preoder   : ");
        preorder(root);


        System.out.println();
        System.out.print("inorder   : ");
        inorder(root);

        System.out.println();
        System.out.print("postorder : ");
        postorder(root);

        System.out.println();
        System.out.println("level order");
        levelorder(root);


        System.out.println("height of tree + : " + heght(root));

        System.out.println("Sum of the tree : " + sum(root));

        System.out.println("Node Count : " + nodecount(root));
    }

}


