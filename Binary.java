// TREES ARE HIERARCHICAL DATA STRUCTURE
// level depth , subtree

// preorder sequence / traversal 
// !.root, 2=> left subtree, right subtree
// class Binary{
//     static class Node {
//         int data;                                                                                                     
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     static class BinaryTree{
//         static int idx = -1;
//         public static Node buildTree(int nodes[]) {
//             idx++;
//             if(nodes[idx] == -1) {
//                 return null;
//             }
//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);
//             return newNode;

//         }
//     }
//     public static void main(String args[]){
//         int nodes[] = {1,2,4,-1,-1,5,-1,-1,5,-1,-1,3,-1,6,-1,-1};
//         System.out.println(BinaryTree.buildTree(nodes).data);
//     }
// }


        // O(n)                                             
// class Binary{
//     static class Node {
//         int data;                                                                                                     
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     static class BinaryTree{
//         static int idx = -1;
//         public static Node buildTree(int nodes[]) {
//             idx++;
//             if(nodes[idx] == -1) {
//                 return null;
//             }
//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);
//             return newNode;

//         }
//     }
//     public static void preorder(Node root) {
//         if(root == null){
//             return;
//         }
//         System.out.print(root.data + " ");
//         preorder(root.left);
//         preorder(root.right);
//     }
//     public static void main(String args[]){
//         int nodes[] = {1,2,4,-1,-1,5,-1,-1,5,-1,-1,3,-1,6,-1,-1};
//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildTree(nodes);
//         preorder(root);
//     }
// }


// inorder traversal
// 1=> left subtree , 2 => root , 3 => right subtree

// class Binary{
//     static class Node {
//         int data;                                                                                                     
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     static class BinaryTree{
//         static int idx = -1;
//         public static Node buildTree(int nodes[]) {
//             idx++;
//             if(nodes[idx] == -1) {
//                 return null;
//             }
//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);
//             return newNode;

//         }
//     }
//     public static void inorder(Node root){
//         if(root == null) {
//             return;
//         }
//         inorder(root.left);
//         System.out.println(root.data+" ");
//         inorder(root.right);
//     }
//     public static void main(String args[]){
//         int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildTree(nodes);
//         inorder(root);
//     }
// }

// postorder traversal  => 1) left , 2) right , 3) root

// class Binary{
//     static class Node {
//         int data;                                                                                                     
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     static class BinaryTree{
//         static int idx = -1;
//         public static Node buildTree(int nodes[]) {
//             idx++;
//             if(nodes[idx] == -1) {
//                 return null;
//             }
//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);
//             return newNode;

//         }
//     }
//     public static void postorder(Node root){
//         if(root == null){
//             return;
//         }
//         postorder(root.left);
//         postorder(root.right);
//         System.out.print(root.data);
//     }
//     public static void main(String args[]){
//         int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildTree(nodes);
//         postorder(root);
//     }
// }



// level order traversal   (BFS traversal)
// queue ka use krenge bcoz of fifo

// import java.util.*;
// class Binary{
//     static class Node {
//         int data;                                                                                                     
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     static class BinaryTree{
//         static int idx = -1;
//         public static Node buildTree(int nodes[]) {
//             idx++;
//             if(nodes[idx] == -1) {
//                 return null;
//             }
//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);
//             return newNode;

//         }
//     }
//     public static void levelOrder(Node root){
//         if(root == null){
//             return;
//         }
//         Queue<Node> q = new LinkedList<>();
//         q.add(root);
//         q.add(null);
//         While(!q.isEmpty()) {
//             Node currNode = q.remove();
//             if(currNode == null){
//                 System.out.println();
//                 if(q.isempty()){
//                     break;
//                 }
//                 else{
//                     q.add(null);
//                 }
//             } else {
//                 System.out.print(currNode.data+" ");
//                 if(currNode.left != null){
//                     q.add(currNode.left);
//                 }
//                 if(currNode.right != null){
//                     q.add(currNode.right);
//                 }

//         }
//     }
//     }
//     public static void main(String args[]){
//         int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
//         BinaryTree tree = new BinaryTree();
//         Node root = tree.buildTree(nodes);
//         levelOrder(root);
//     }
// }


// COUNT OF NODES
// import java.util.*;
// class Binary{
//     static class Node {
//         int data;                                                                                                     
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     static class BinaryTree{
//         static int idx = -1;
//         public static Node buildTree(int nodes[]) {
//             idx++;
//             if(nodes[idx] == -1) {
//                 return null;
//             }
//             Node newNode = new Node(nodes[idx]);
//             newNode.left = buildTree(nodes);
//             newNode.right = buildTree(nodes);
//             return newNode;
//         }

        
//     }
//     public static void levelOrder(Node root){
//         if(root == null){
//             return;
//         }
//         Queue<Node> q = new LinkedList<>();
//         q.add(root);
//         q.add(null);
//         while(!q.isEmpty()){
//             Node currNode = q.remove();
//             if(currNode == null){
//                 System.out.println();
//                 if (q.isEmpty()){
//                     break;
//                 }
//                 else{
//                     q.add(null);
//                 }
//             } else {
//                 System.out.print(currNode.data+" ");
//                 if(currNode.left != null){
//                         q.add(currNode.left);
//                 }
//                 if(currNode.right != null){
//                     q.add(currNode.right);
//                 }

//         }
//     }
//     }
// //     public static int count(Node root){
// //         if(root == null){
// //                 return 0;
// //         }
// //         int leftNodes = count(root.left);
// //         int rightNodes = count(root.right);
// //         return leftNodes + rightNodes + 1;
// //     }
// //     public static int sum(Node root){
// //         if(root == null){
// //                 return 0;
// //         }
// //         int leftsum = sum(root.left);
// //         int rightsum = sum(root.right);
// //         return leftsum + rightsum + root.data;
// // //     }
// //         public static int height(Node root){
// //                 if(root == null){
// //                         return 0;
// //                 }
// //                 int leftHeight = height(root.left);
// //                 int rightHeight = height(root.right);
// //                 int myHeight = Math.max(leftHeight, rightHeight) + 1;
// //                 return myHeight;
// //         }


// //     public static void main(String args[]){
// //         int nodes[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};
// //         BinaryTree tree = new BinaryTree();
// //         Node root = tree.buildTree(nodes);
// //         System.out.println(height(root));
// //     }
// // }


// import java.util.*;
// class Binary{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n = sc.nextInt();
//                 int arr[] = new int[n];
//                 for(int i=0;i<n;i++){
//                         arr[i] = sc.nextInt();
//                 }

//                 HashMap<Integer,Integer> map = new HashMap<>();
//                 for(int i=0;i<n;i++){
//                         if(map.containsKey(arr[i])){
//                                 map.put(arr[i],map.get(arr[i])+1);
//                         }
//                         else{
//                                 map.put(arr[i],1);
//                         }
//                 }
//                 for(int key : map.keySet()){
//                         System.out.println(key+" => "+map.get(key));
//                 }
//         }
// }


import java.util.*;
class Binary{
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int arr[] = new int[n];
                for(int i=0;i<n;i++){
                        arr[i] = sc.nextInt();
                }
                boolean flag = true;
                for(int i=0;i<n-1;i++){
                        if(arr[i] > arr[i+1]){
                                flag = false;
                                break;
                        }
                }
                if(flag){
                        System.out.println(" not SORTED");
                } else{
                        System.out.print("Sorted");
                }
        }
}
