// **************************************************** HASHSET **********************************************************************

// DUPLICATE NOT ALLOWED
// insert , search,delete => O(1)
// import java.util.HashSet;
// import java.util.Iterator;
// public class Hashsets{
//     public static void main(String args[]){
//         HashSet<Integer> set = new HashSet<>();
//         // INSERT
//         set.add(1);
//         set.add(4);
//         set.add(3);
        // set.add(4); 
        // System.out.println(set.size());
        // System.out.println(set);

        // search(contains)
        // if(set.contains(1)){
        //     System.out.println("never");
        // }
        // if(!set.contains(2)){
        //     System.out.println("hey");
        // }
        // // delete
        // set.remove(4);
        // if(!set.contains(4)){
        //     System.out.println("hii");
        // }

        // it.hasnext => check krta h or koi element h kya
        // it.next => un elements ko printt krata h
//         Iterator it = set.iterator();
//         while(it.hasNext()){
//             System.out.println(it.next());
//         }

//     }
// }

//   =============================================== HASHMAP =================================================

// if you want to store in pairs like key (unique):value(mutable,same)
// unordered
// map.Entry<String, integer>e:map.entryset();

// insert in hashmap(exist => iw will get update), (not exist => a new key word make)
// search (exist => value) , (Doesnt exist => null) 
// import java.util.*;
// public class Hashmaps{
//         public static void main(String args[]){
//                 HashMap<String, Integer> map = new HashMap<>();
//                 // (add )insertion
//                 map.put("INDIA", 120);
//                 map.put("CHINA", 30);
//                 map.put("US",48);
//                 // System.out.println(map);
                // map.put("INDIA" , 130);
                // System.out.println(map);
                
                // // search (look up)
                // if(map.containsKey("CHINA")){
                //         System.out.println("key is present in map");
                // }
                // else{
                //         System.out.println("KEY IS NOT PRESENT");
                // }
                // System.out.println(map.get("CHIN"));
                // for(Map.Entry<String, Integer> e : map.entrySet()){
                //         System.out.print(e.getKey() );
                //         System.out.println( e.getValue() );
                // }

                // map.remove("INDIA");
                // System.out.println(map);

//         }
// }

// INTERNAL IMPLEMENTATION OF HASHMAP AS AN ARRAY OF LINKED LIST

//hashing => data from change
// lambda = n/N   n(nodes) = 6, N (size)= 4 , lambda <= k(const value)(threshold value)
// rehashing => lambda bad jaye to ,(chote arrst ko big array m convert ens) , (bucket idx bhi change hota h)

// put =O(lambda) , Worst csase = O(n)
// get,remove

// public class Hashmaps{
//         Static class HashMap>k, V>{
//                 private class Node{
//                         K key;
//                         V value;

//                         public Node(K key, V value){
//                                 this.key = key;
//                                 this.value = value;

//                         }
//                 }
//                         private int n;
//                         private int N;
//                         private LinkedList<Node> buckets[];

//                         public HashMap() {
//                                 this.N = 4;
//                                 this.buckets = new LinkedList[4];
//                                 for(int i=0;i<4;i++){
//                                         this.buckets[i] = new LinkedList<>();
//                                 }
//                         }
//                         public int hashfunction(K Key){
//                                 int bi = key.hashCode();
//                                 return Math.abs(bi) % N;

//                         }
//                         private int searchInLL(K Key, int bi){
//                                 LinkedList<Node> ll = bucket(bi);
//                                 int di = 0;
//                                 for(int i=0;i<ll.size();i++){
//                                         if(ll.get(i).key == key){
//                                                 return i;
//                                         }
//                                 }
//                                 return -1;
//                         }
//                         private void rehash(){
//                                 LinkedList<Node> oldBucket[] = buckets;
//                                 buckets = new LinkedList(N*2);
//                                 for(int i=0;i<N*2;i++){
//                                         buckets[i] = new LinkedList<>();
//                                 }
//                                 for(int i=0;i<oldBucket.length;i++){
//                                         LinkedList<Node> ll = oldBucket[i];
//                                         for(int j=0;j<ll.size();j++){
//                                                 Node node = ll.get(j);
//                                                 put(node.key, node.value);
//                                         }
//                                 }
//                         }
//                         public void put(K Key,  V value) {
//                                 int bi = hashfunction(Key);
//                                 int di = searchInLL(Key, bi);
//                                 if(di == -1){
//                                         buckets[bi].add(new Node(Key, value));
//                                         n++;
//                                 }else{
//                                         buckets[bi].get(di);
//                                         data.value = value;
//                  }
//                  double lambda = (double)n / N;
//                  if(lambda > 2.0){
//                         rehash;

//                  }
//                         }

//                         public Static void main(String args[]){


//                         }

                
//         }
// }

// import java.util.*;
// public class HashMaps{
//         public static void MajorityE(int nums[]){
//                 HashMap<Integer, Integer> map = new HashMap<>();
//                 int n = nums.length;
//                 for(int i=0;i<n;i++){
//                         if(map.containsKey(nums[i])){
//                                 map.put(nums[i],map.get(nums[i])+1);
//                         }
//                         else{
//                                 map.put(nums[i],1);
//                         }

//                 }
//                 for(int Key : map.keySet()) {
//                         if(map.get(Key) > n/3){
//                                 System.out.println(Key);
//                         }
//                 } 
//         }
//         public static void main(String args[]){-
//                int nums[] = {1,3};
//                MajorityE(nums);

//         }
// }


// union  => O(n)
// import java.util.*;
// public class Hashmaps{
//         public static int union(int arr1[] , int arr2[]){
//                 HashSet<Integer> set = new HashSet<>();
//                 for(int i=0;i<arr1.length;i++){
//                         set.add(arr1[i]);
//                 }
//                 for(int j=0;j<arr2.length;j++){
//                         set.add(arr2[j]);
//                 }
//                 return set.size();
//         }
//         public static void main(String args[]){
//                 int arr1[] = {7, 3, 9}; 
//                 int arr2[] = {6,3,9,2,9,4};
//                 System.out.println(union(arr1,arr2));
//         }

// }


//intersection                                                                                                           
// import java.util.*; 
// public class Hashmaps{
//         public static int intersection(int arr1[],int arr2[]){
//                 HashSet<Integer> set = new HashSet<>();
//                 int count = 0;
//                 for(int i=0;i<arr1.length;i++){
//                         set.add(arr1[i]);
//                 }
//                 for(int j=0;j<arr2.length;j++){
//                         if(set.contains(arr2[j])){
//                                 count++;
//                                 set.remove(arr2[j]);
//                         }
//                 }
//                 return count;
//         }
//         public static void main(String args[]){
//                 int arr1[] = {7,3,9};
//                 int arr2[] = {6,3,9,2,9,4};
//                 System.out.println(intersection(arr1, arr2));

//         }
// }


// FIND ITINERY FROM TICKET
// import java.util.*;
// public class Hashmaps{
//         public static void ITINERY(HashMap<String, String> tick){
//                 HashMap<String, String> revMap = new HashMap<>();
//                 for(String Key : tick.keySet()){
//                         revMap.put(tick.gret(Key),key);
//                 }
//                 for(String Key : tick.keySet()){
//                         if(!revMap.containsKey(Key)){
//                                 return Key;
//                         }
//                 }
//                 return null;
//         }
//         public static void main(String args[]){
//                 HashMap<String, String> tickets = new HashMap<>();
//                 tickets.put(key:"chennai", value:"bengaluru");
//                 tickets.put(key:"mumbai", value:"delhi");
//                 tickets.put(key:"goa", value:"chennai");
//                 tickets.put(key:"delhi", value:"goa");
//                 String start= getStart(tickets);

//         }
// }

//

