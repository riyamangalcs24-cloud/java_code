// TRIE DATA STRUCTURE (PREFIX, DIGITAL SEARCH, RETRIEVEL TREE)
//trie is k-ary tree  , k-ary=> jinke kth children hote h 
// skewed =>  1 taraf jhuka hua , AVL => O(logn)
// use => if many words given and you want to search / store for this 
// what is trie => array of string 
// time complexiry => O(l) => L = length
// search fast
// root is empty node
// preffix is not repeated


// public class Trie{
//     static class Node {
//         Node[] children;
//         boolean eow;

//         public Node(){
//             children = new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node();
//     public static void insert(String word) {
        
//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';
//             if(root.children[idx] == null){
//                 root.children[idx] = new Node();
//             }
//             if(i == word.length()-1) {
//                 root.children[idx].eow = true;
//             }
//             root = root.children[idx];
//         }
//     }




// SEARCH
// public class Trie{
//     static class Node {
//         Node[] children;
//         boolean eow;

//         public Node(){
//             children = new Node[26];
//             for(int i=0;i<26;i++){
//                 children[i] = null;
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node();
//     public static void insert(String word) {

//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) - 'a';
//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i == word.length()-1) {
//                 curr.children[idx].eow = true;
//             }
//            curr = curr.children[idx];
//         }
//     }
//     public static boolean search(String key){
//         Node curr = root;
//         int level = 0;
//         int len = key.length();
//         int idx = 0;
//         Node curr = root;
//         for(;level<len;level++){
//             idx = key.charAt(level) - 'a';
//             if(curr.children[idx] == null){
//                 return false;
//             }
//             curr = curr.children[idx];
//         }
//         return curr.eow == true;
//     }
//     public static void main(String args[]){
//         String words[] = {"the","a","there","their","any"};
//         for(int i=0;i<words.length;i++){
//             insert(words[i]);
//         }
//         System.out.println(search("their"));
//         System.out.println(search("thor"));

//     }
// }



//    WORD BREAK PROBLEM
// class Trie{
//     public static boolean wordBreak(String key){
//         if(key.length() == 0){
//             return true;

//         }
//         for(int i=1;i<=key.length();i++){
//             String firstPart = key.substring(beginIndex:0,i);
//             String secPart = key.substring(i);
//             if(search(firstPart) && wordBreak(secPart)){
//                 return true;
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         String word[] = {"i","like","samsung"};
//         String key = "ilikesamsung";
//         for(int i=0;i<words.length;i++){
//             insert(words[i]);
//         }
//         System.out.println(wordBreak(key));
//     }
// }

// public class trie{
//     static class Node {
//         Node[] children;
//         boolean eow;
//         public Node(){
//             children = new Node[26];
//             for(int i=0; i<26;i++){
//                 children[i] = null;
//             }
//             eow = false;
//         }
//     }
//     static Node root = new Node();
//     public static void insert(String word) {
//         Node curr = root;
//         for(int i=0;i<word.length();i++){
//             int idx = word.charAt(i) -'a';
//             if(curr.children[idx] == null){
//                 curr.children[idx] = new Node();
//             }
//             if(i == word.length()-1){
//                 curr.children[idx].eow = true;
//             }
//             curr = curr.children[idx];
//         }
//     }
    // public static boolean Start(String prefix){
    //     Node curr = root;
    //     for(int i=0;i<prefix.length();i++){
    //         int idx = prefix.charAt(i) - 'a';
    //         if(curr.children[idx] == null) {
    //             return false;
    //         }
    //         curr = curr.children[idx];
    //     }
    //     return true;
    //         }
    // public static int countNode(Node root) {
    //     if(root == null){
    //         return 0;
    //     }
    //     int count = 0;
    //     for(int i=0;i<26;i++){
    //         if(root.children[i] != null){
    //             count+= countNode(root.children[i]);
    //         }
    //     }
    //     return count+1;
    // }

    

    public static void main(String args[]){
        // String words[] = {"apple","app","mango","man","woman"};
        // String prefix = "app";
        // for(int i=0;i<words.length;i++){
        //     insert(words[i]);
        // }
        // // System.out.println(start(prefix));
        String str = "apple";
        for(int i=0;i<str.length();i++){
            String suffix = str.substring(i);
            insert(suffix);
        }
        System.out.println(countNode(root));
    }
}



// count unique substring 
//1 => find all suffix of string, create a trie from suffix, total no of trie = count of unique prefix

