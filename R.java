// import java.util.Scanner;
// class R{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {0,1,9,8,4,0,0,2,7,0,6,0,9};
//         int n = arr.length;
//         int count = 0;
//         for(int i=0;i<n;i++){
//             if(arr[i] != 0){
//                 arr[count++] = arr[i];
//             }
//         }
//         while(count < n){
//             arr[count++] = 0;
//         }
//         for(int i=0;i<n;i++){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// import java.util.*;
// class R{
//     public static void main(String args[]){
//         ArrayList<String> list = new ArrayList<String>();
//         list.add("shoes");
//         list.add("MAKEUP");
//         list.add("LAPTOP");
//         list.add("MOBILE");
//         list.add("cloth");
//         System.out.println(list);
//         list.remove(2);
//         System.out.println(list);
//         list.set(1,"Running Shoes");
//         System.out.println(list);
//         System.out.println(list.size());
//     }
// }

// import java.util.*;
// class R{
//     public static void main(String args[]){
//         ArrayList<String> list = new ArrayList<>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             list.add(sc.next());
//         }
//         list.remove(3);
//         System.out.println(list);
//         list.set(0,"radha");
//         list.get(3);
//         System.out.println(list);
       
//     }
// }

// import java.util.*;
// class R{
//     public static void main(String args[]){
//         ArrayList<String> list = new ArrayList<String>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             list.add(sc.next());
//         }
//         list.set(1,"ranja ram");
//         list.remove(1);
//         System.out.println(list);
//         System.out.println(list.size());     
//     }
// }


// import java.util.*;
// class R{
//     public static void main(String args[]){
//         ArrayList<String> list = new ArrayList<String>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             list.add(sc.next());
//         }
//         list.set(1,"ranja ram");
//         list.remove(1);
//         System.out.println(list);
//         System.out.println(list.size());     
//     }
// }

// import java.util.*;
// class R{
//     public static void main(String args[]){
//         ArrayList<Integer> list = new ArrayList<Integer>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             list.add(sc.nextInt());
//         }
//         for(int i=0;i<list.size();i++){
//             if(list.get(i) < 0){
//                 System.out.println(list.get(i));
//             }
//         }
//     }
// }

// import java.util.*;
// class R{
//     public static void main(String args[]){
//         ArrayList<Integer> list = new ArrayList<Integer>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             list.add(sc.nextInt());
//         }
//         int sum = 0;
//         for(int i=0;i<list.size();i++){
//             sum += list.get(i);
//         }
//         System.out.println(sum);
//     }
// }


import java.util.*;
class R{
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<Integer>();
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0;i<list.size();i++){
            if(list.get(i) > max){
                max = list.get(i);
            }
            if(list.get(i) < min){
                min = list.get(i);
            }
        }
        System.out.println(max);
        System.out.println(min);
      
    }
}


