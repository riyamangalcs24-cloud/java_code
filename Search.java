// 1 => *BINARY TREE
// 1 => LEFT SUBTRREE NODE < ROOT
// 2 => RIGHT SUBTRRE nODE > ROOT
///3 => BOTH ARE ALSO BST WITH NO DUPLICATES
// inorder traversal of bst gives a sorted sequence
// O(H) , BST make a search efficient
// how to build a bst => 0

// class Search{
//     static class Node{
//         int data;
//         Node left;
//         Node right;
//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//     }
//     if(root.data > val){
//         root.left = insert(root.left,val);
//     }
//     else{
//         root.right = insert(root.right,val);
//     }
//     return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.println(root.data+" ");
//         inorder(root.right);
//     }
//     public static void main(String args[]){
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;
//         for(int i=0;i<values.length;i++){
//             root = insert(root, values[i]);
//         }
//         inorder(root);
//         System.out.println();
         
//     }
// }


// root > key => left subtree
// rooot == key => tree found
//root < key => right subtree
// class Search{
//     static class Node{
//         int data;
//         Node left;
//         Node right;
//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//     }
//     if(root.data > val){
//         root.left = insert(root.left,val);
//     }
//     else{
//         root.right = insert(root.right,val);
//     }
//     return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.println(root.data+" ");
//         inorder(root.right);
//     }
//     public static boolean Searcht(Node root,int key){
//         if(root == null){
//             return false;
//         }
//         if(root.data > key){
//             return Searcht(root.left,key);
//         }
//         else if(root.data == key){
//             return true;
//         }
//         else{
//             return Searcht(root.right,key);
//         }
//     }
//     public static void main(String args[]){
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;
//         for(int i=0;i<values.length;i++){
//             root = insert(root, values[i]);
//         }
//         inorder(root);
//         System.out.println();
         
//         if(Searcht(root,6)){
//             System.out.println("found");
//         } else{
//             System.out.println("not found");
//         }
//     }
// }




// delete a node 
// 3 cases => No child (Leaf Node)
// one child
// two children // inorder successor => left most in right subtree
// inorder sucessor always 0 or 1 chikd

// class Search{
//     static class Node{
//         int data;
//         Node left;
//         Node right;
//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//     }
//     if(root.data > val){
//         root.left = insert(root.left,val);
//     }
//     else{
//         root.right = insert(root.right,val);
//     }
//     return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }
//     public static Node delete(Node root,int val){
//         if(root.data > val){
//             root.left = delete(root.left,val);
//         } else if(root.data < val){
//             root.right = delete(root.right,val);
//         }
//         else{ // root.dta = val
//             // case 1 
//             if(root.left == null && root.right == null){
//                 return null;

//             // case 2
//             }
//             if(root.left == null){
//                 return root.right;
//             }
//             else if(root.right == null){
//                 return root.left;
//             }
//             // case 3
//             Node IS = inorderSuccessor(root.right);
//             root.data = IS.data;
//             root.right = delete(root.right, IS.data);
//         }
//         return root;
//     }
//     public static Node inorderSuccessor(Node root){
//         while(root.left != null){
//             root = root.left;
//         }
//         return root;
//     }
//     public static void main(String args[]){
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;
//         for(int i=0;i<values.length;i++){
//             root = insert(root, values[i]);
//         }
//         inorder(root);
//         System.out.println();
         
//         delete(root,4);
//         delete(root,7);
//         inorder(root);
//     }
// }




// print in range

// class Search{
//     static class Node{
//         int data;
//         Node left;
//         Node right;
//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//     }
//     if(root.data > val){
//         root.left = insert(root.left,val);
//     }
//     else{
//         root.right = insert(root.right,val);
//     }
//     return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.println(root.data+" ");
//         inorder(root.right);
//     }
//     public static Node printRange(Node root,int x, int y){
//         if(root == null){
//             return;
//         }
//         if(root.data >= x && root.data <= y){
//             printRange(root.left,x,y);
//             System.out.print(root.data+" ");
//             printRange(root.right,x,y);
//         }
//         else if(root.data >= y){
//             printRange(root.left,x,y);
//         }
//         else{
//             printRange(root.right,x,y);
//         }
//     }
//     public static void main(String args[]){
//         int values[] = {8,5,3,1,4,6,10,11,14};
//         Node root = null;
//         for(int i=0;i<values.length;i++){
//             root = insert(root, values[i]);
//         }
//         inorder(root);
//         System.out.println();
//         printRange(6,10);
//     }
// }

// root to leaf path

// class Search{
//     static class Node{
//         int data;
//         Node left;
//         Node right;
//         Node(int data){
//             this.data = data;
//             this.left = null;
//             this.right = null;
//         }
//     }
//     public static Node insert(Node root,int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//     }
//     if(root.data > val){
//         root.left = insert(root.left,val);
//     }
//     else{
//         root.right = insert(root.right,val);
//     }
//     return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.println(root.data+" ");
//         inorder(root.right);
//     }
//     public static void printRoot(Node root,ArrayList<Integer>path){
//         if(root.leaf == null && root.right == null){
//             path.add(root.data);

//         }
//         else{
//         printRoot(root.left,path);
//         printRoot(root.right, path);
//         }
//         path.remove(path.size()-1)
//     }
//     public static void main(String args[]){
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;
//         for(int i=0;i<values.length;i++){
//             root = insert(root, values[i]);
//         }
//         inorder(root);
//         System.out.println();
         
//     }
// }