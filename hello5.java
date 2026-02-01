// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int i=0;i<n;i++){
//             map.put(arr[i],map.getOrDefault(arr[i],0)+1);
//         }
//         System.out.println(map);
//     }

// }

// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int base = sc.nextInt();
//         int exp =  sc.nextInt();
//         long result = 1;
//         for(int i=1;i<=exp;i++){
//             result *= base;
//         }
//         System.out.println(result);
//     }
// }

// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int i=0;i<n;i++){
//             map.put(arr[i],map.getOrDefault(arr[i],0)+1);
//         }
//         for(Map.Entry<Integer,Integer> e: map.entrySet()){
//             System.out.println(e.getKey()+" : "+e.getValue());
//         }
//     }
// }

// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=n-1;i>=0;i--){
//             System.out.println(arr[i]);
//         }        
//     }
// }

// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         boolean isSorted = true;
//         for(int i=0;i<n-1;i++){
//             if(arr[i] > arr[i+1]){
//                 isSorted = false;
//                 break;
//             }
//         }
//         if(isSorted){
//             System.out.println("SORTED");
//         } else{
//             System.out.println("NOT SORTED");
//         }
//     }

// }

// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int i=0;i<n;i++){
//             map.put(arr[i],map.getOrDefault(arr[i],0)+1);
//         }
//         for(Map.Entry<Integer,Integer> e : map.entrySet()){
//             System.out.println(e.getKey()+"=>"+e.getValue());
//         }
//     }
// }

// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         Stack<Integer> s = new Stack<>();
//         while(n > 0){
//             s.push(n % 10);
//             n /= 10;
//         }
//         while(!s.isEmpty()){
//             System.out.print(s.pop());
//         }
//     }
// }


// import java.util.*;
// class hello5{
//     public static void main(String args[]){
//         Stack<Integer> st = new Stack<Integer>();
//         st.push(4);
//         st.push(5);
//         st.push(9);
//         st.push(8);
//         int mid = st.size()/2;
//         System.out.println(st.get(mid));
//     }
// }

import java.util.*;
public class hello5{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    static class BinaryTree {
        static int idx = -1;
        public static Node buildTree(int nodes[]){
            idx++;
            if(nodes[idx]  == -1){
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }
    }
    public static void preorder(Node root){
        if(root == null){
            return;
        }
        System.out.println(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void postorder(Node root){
        if(root == null){
            return;
        }
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }
    public static void levelorder(Node root){
        if(root == null){
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);

        while(!q.isEmpty()){
            Node currNode = q.remove();
            if(currNode == null){
                System.out.println();
                if(!q.isEmpty()){
                    break;
                } else{
                    q.add(null);
                }
            } else{
                System.out.println(currNode.data+" ");
                if(currNode.left != null){
                    q.add(currNode.left);
                }
                if(currNode.right != null){
                    q.add(currNode.right);
                }
            }
        }
    }
    public static void main(String args[]){
        int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.print(root.data);
        preorder(root);
        postorder(root);
        inorder(root);
        levelorder(root);
    }
}