// REMOVE DUPLICATE 

// import java.util.*;
// class DR{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashSet<Integer> set = new HashSet<>();
//         for(int i=0;i<arr.length;i++){
//             if(set.add(arr[i])){
//                 System.out.println(arr[i]);
//             }
//         }
//     }
// }

// frequency
// import java.util.*;
// class DR{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashMap<Integer,Integer> map = new HashMap<>();
//         for(int i=0;i<n;i++){
//             if(map.containsKey(arr[i])){
//                 map.put(arr[i],map.get(arr[i]+1));
//             } else{
//                 map.put(arr[i],1);
//             }
//         }
//         for(int key : map.keySet()){
//             System.out.println(key+":"+map.get(key));
//         }
//     }
// }

// missing num

// sum
// import java.util.*;
// class DR{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum = n;
//         while(sum >= 10){
//             int temp = sum;
//             sum = 0;
//             while(temp > 0){
//                 int ld = temp % 10;
//                 sum += ld;
//                 temp /= 10;
//             }

//         }
//         System.out.println(sum);
//     } 
// }

// import java.util.*;
// class DR{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int base = sc.nextInt();
//         int exp =  sc.nextInt();
//         long result = 1;
//         for(int i=1;i<=exp;i++){
//             result = result *base;
//         }
//         System.out.println(result);
//     }
// }

// import java.util.*;
// class DR{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String word[] = str.trim().split("\\s+");
//         System.out.println(word.length);
//     }
// }

