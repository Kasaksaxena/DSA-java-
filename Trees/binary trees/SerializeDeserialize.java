import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SerializeDeserialize {

    static class TreeNode{
        int val ;
        TreeNode left , right;
        TreeNode(int val){
            this.val = val;
        }
    }

    static TreeNode buildtree(int[] arr){
        if(arr[0] == -1 || arr.length == 0){
            return null;
        }

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int i =1 ;
        while(i < arr.length){
            TreeNode curr =q.poll();

            if(arr[i] != -1){
                curr.left = new TreeNode(arr[i]);
                q.offer(curr.left);
            }
            i++;

            if(i < arr.length  && arr[i] != -1){
                
                curr.right = new TreeNode(arr[i]);
                q.offer(curr.right);
            }
            i++;
        }
    return root;
    }

    static  void serialize(TreeNode root , StringBuilder sb){
        if(root == null){
            sb.append("#,");
            return;
        }
        sb.append(root.val).append(",");

        serialize(root.left ,sb);
        serialize(root.right ,sb);

    }

    static TreeNode deserialize(String data){
        String[] values = data.split(",");
        Queue<String> q = new LinkedList<>();

        for(String value : values){
            if(!value.isEmpty()){
                q.offer(value);
            }
        }
    return buildfromstring(q);

    }
    static TreeNode buildfromstring(Queue<String> q){
        String value = q.poll();

        if(value.equals("#")){
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(value));

        root.left =buildfromstring(q);
        root.right =buildfromstring(q);

    return root;
    }
        static void inorder(TreeNode root) {

        if (root == null) {
            return;
        }

        inorder(root.left);

        System.out.print(root.val + " ");

        inorder(root.right);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Build original tree
        TreeNode root = buildtree(arr);
        // serialize
        StringBuilder sb = new StringBuilder();
        serialize(root, sb);
        String data = sb.toString();
        System.out.println("Serailized");
        System.out.println(data);
                TreeNode newRoot = deserialize(data);

        System.out.println("Inorder after deserialization:");

        inorder(newRoot);
    }


}
    

