public class BalancedbinaryTreecheck {

    static class TreeNode{
        int val;
        TreeNode left,right;
        TreeNode(int val){
            this.val = val;
        }
    }

    static boolean balancedtree(TreeNode root){
        
        return heightbal(root) != -1;
    }

    static int heightbal(TreeNode root){
        if(root == null){
            return 0;
        }

        int left = heightbal(root.left);

        if(left == -1){
            return -1;
        }
        
        int right = heightbal(root.right);

        if(right == -1){
            return -1;
        }

        if(Math.abs(left - right) > 1){
            return -1;
        }

    return 1 + Math.max(left , right);
    }

    public static void main(String[] args){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        
        System.out.println(balancedtree(root));
    }
    
}
