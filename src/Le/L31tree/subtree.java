package Le.L31tree;

import Le.L30Binaytree.Node;
import Le.L30Binaytree.binarytree;
import com.sun.source.tree.BinaryTree;

public class subtree {


    public static boolean subtree(Node root, Node subroot) {

        if (root == null) {
            return false;
        }

        if (root.data == subroot.data) {
            if (isidentical(root, subroot)) {
                return true;
            }
        }
//        boolean leftans = subtree(root.left , subroot);
//        boolean rightans = subtree(root.right , subroot);
//
        return subtree(root.left, subroot) || subtree(root.right, subroot);

    }

    public static boolean isidentical(Node node, Node subroot) {
        if (node == null && subroot == null) {
            return true;
        } else if (node == null || subroot == null || node.data != subroot.data) {
            return false;
        }

        if (!isidentical(node.left ,subroot.left)){
            return false ;
        }
        if (!isidentical(node.right, subroot.right)) {
            return false;
        }

        return true ;

    }


    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, 6, -1, -1, 7, -1, -1};

        Node root = binarytree.buildtree(nodes);
        Node subroot = new Node(2 );
        subroot.left = new Node(4);
        subroot.right = new Node(5);

        System.out.println(subtree(root,subroot));
    }
}
