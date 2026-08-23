import java.util.*;
public class KthSmallestBST {
    static int count =0;
    static int ans = -1;

    static class TreeNode{
        int val ;
        TreeNode left , right;

        TreeNode(int val){
            this.val = val;
        }
    }

    static void inorder(TreeNode root , int k){
        if(root == null){
            return;
        }
    

        inorder(root.left,k);
        count++;

        if(count == k){
            ans = count;
            return;
        }
        inorder(root.right ,k);

    }

    static TreeNode buildtree(int[] arr){
        if(arr.length == 0 || arr[0] == -1){
            return null;
        }
        TreeNode root = new TreeNode(arr[0]);

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int i = 1;
        while(i < arr.length){
            TreeNode curr = q.poll();

            if(arr[i] != -1){
                curr.left = new TreeNode(arr[i]);
                q.offer(curr.left);
        }
            i++;
            if(arr[i] != -1 && i < arr.length){
                curr.right = new TreeNode(arr[i]);
                q.offer(curr.right);

            }
            i++;
        }
     return root;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i <n;i++){
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        TreeNode node = buildtree(arr);
        inorder(node,k);

        System.out.println(ans);
    }

    
}
