import java.util.*;

class IdenticalTree {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    static boolean isSameTree(TreeNode p, TreeNode q) {
        return check(p, q);
    }

    static boolean check(TreeNode p, TreeNode q) {

        // Case 1: both are null
        if (p == null && q == null) {
            return true;
        }

        // Case 2: only one is null
        if (p == null || q == null) {
            return false;
        }

        // Case 3: values are different
        if (p.val != q.val) {
            return false;
        }

        // Case 4: current values match,
        // so check left AND right
        return check(p.left, q.left)
                && check(p.right, q.right);
    }

    public static void main(String[] args) {

        /*
                Tree 1:          Tree 2:

                    1                1
                   / \              / \
                  2   3            2   3
        */

        TreeNode p = new TreeNode(1);
        p.left = new TreeNode(2);
        p.right = new TreeNode(3);

        TreeNode q = new TreeNode(1);
        q.left = new TreeNode(2);
        q.right = new TreeNode(3);

        System.out.println(isSameTree(p, q));
    }
}