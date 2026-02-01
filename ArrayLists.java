// ARRAY LIST 

// DATA STRUCTUER

// import java.util.ArrayList;
// import java.util.Collections;  // sorting k lia
// class ArrayLists{
//     public static void main(String args[]){
//         ArrayList<Integer> list = new ArrayList<Integer>();
//         // add elements
//         list.add(0);
//         list.add(2);
//         list.add(1);
//         System.out.println(list);
//         // get elemnt
//         int element = list.get(2);
//         System.out.println(element);  // element ko idx krta h

//         // add ele in b/w 
//         list.add(1,5);
//         System.out.println(list);

//         // set element
//         list.set(0,5);
//         System.out.println(list);

//         // delete elemnt
//         list.remove(0);
//         System.out.println(list);

// //         // size
//         int size = list.size();
//         System.out.println(size);

//         // loops
//         for(int i=0;i<list.size();i++){
//             System.out.print(list.get(i));

//         }
//         System.out.println();
//          // sorting

//         Collections.sort(list);
//         System.out.println(list);
//     }
// }

// ============================== COLLECTION FRAMEWORK =========================================

// LIST INTERFACES => array list, linked list, stack
// queue
// set // map

// import java.util.ArrayList;
// import java.util.Scanner;
// class ArrayLists{
//     public static void main(String args[]){
//         ArrayList<Integer> list = new ArrayList<>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             int a = sc.nextInt();
//             list.add(a);
//         }
//         System.out.println(list);
//     }
// }

// import java.util.ArrayList;
// class ArrayLists{
//     public static void main(String args[]){
//         ArrayList<String> a = new ArrayList<String>();
//         a.add("MATHURA");
//         a.add("JAIPUR");
//         a.add("MUMBAI");
//         a.add("HELLO");
//         for(int i=0;i<a.size();i++){
//             System.out.println(a.get(i));
//         }
//         a.remove(0);
//         System.out.println(a);
//         int size = a.size();
//         System.out.println(size);
//     }
// }


// import java.util.ArrayList;
// class ArrayLists{
//     public static void main(String args[]){
//         ArrayList<Integer> a = new ArrayList<>();
//         a.add(1);
//         a.add(4);
//         a.add(7);
//         a.add(9);
//         a.set(1,6);
//         for(int i=0;i<a.size();i++){
//             if(i % 2 == 0){
//             System.out.println(i);
//             }
//         }       
//     }
// }

// import java.util.ArrayList;
// class ArrayLists{
//     public static void main(String args[]){
//         ArrayList<Integer> a = new ArrayList<Integer>();
//         a.add(1);
//         a.add(4);
//         a.add(7);
//         a.add(9);
//         int max = Integer.MIN_VALUE;
//         int min = Integer.MAX_VALUE;
//         for(int num:a){
//             if(num>max){
//                 max = num;
//             } 
//             if(num < min){
//                 min = num;
//             }
//         }
//         System.out.println(min);
//         System.out.println(max);
//         System.out.println(a);
//     }
// }


