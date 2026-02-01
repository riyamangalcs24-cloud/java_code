// public class Recursion2{
//     public static void main(String args[]){
//         int n = 1;
//         Printnum(n);
//     }
//         public static void Printnum(int n){
//             if(n == 6){
//                 return;
//             }
//             System.out.println(n);
//             Printnum(n+1);
//         }
// }

// public class Recursion2{
//     public static void main(String args[]){
//         int n = 5;
//         System.out.println(PrintSum(n));
//     }
//     public static int PrintSum(int n){
//         if(n == 0){
//             return 0;
//         }
//         return n + PrintSum(n-1);
//     }
// }


// public class Recursion2{
//     public static void printGcd(int a,int b,int n){
//         if(n == 0){
//             return;
//         }
//         int c = a+b;
//         System.out.print(c+" ");
//         printGcd(b,c,n-1);
//     }
//     public static void main(String args[]){
//         int a = 0;
//         int b = 1;
//         int n = 7;
//         System.out.print(a+" ");
//         System.out.print(b+" ");
//         printGcd(a,b,n-2);
//     }


// class Recursion2{
//     public static void main(String args[]){
//         int n = 1;
//         printNum(n);
//     }
//     public static void printNum(int n){
//         if(n == 6){
//             return;
//         }
//         System.out.println(n);
//         printNum(n+1);
//     }
// }

// class Recursion2{
//     public static void main(String args[]){
//         int n = 5;
//         System.out.println(printSum(n));
//     }
//     public static int printSum(int n){
//         if(n == 1){
//             return 1;
//         }
//         return n * printSum(n-1);
//     }
// }\


// class Recursion2{
//     public static void main(String args[]){
//         int arr[] = {1,2,3,4,5,9};
//         int left = 0;
//         int right = arr.length-1;
//         while(left < right){
//             int temp = arr[left];
//             arr[left] = arr[right];
//             arr[right] = temp;
        
//         left++;
//         right--;
//         }
//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }

// import java.util.*;
// class Recursion2{
//     public static void main(String args[]){
//         int arr[] = {1,2,3,3,1};
//         int left = 0;
//         int right = arr.length-1;
//         while(left < right){
//             if(arr[left] != arr[right]){
//                 System.out.println("false");
//             }
//             left++;
//             right--;
//         }
//         System.out.println("true");
//     }
// }

// import java.util.*;
// class Recursion2{
//     public static void main(String args[]){
//         int arr[] = {1,2,3,4};
//         Stack<Integer> stack = new Stack<>();
//         for(int i=0;i<arr.length;i++){
//             stack.push(arr[i]);
//         }
//         for(int i=0;i<arr.length;i++){
//             arr[i] = stack.pop();
//         }
//         for(int x : arr){
//             System.out.println(x+" ");
//         }
//     }
// }

// import java.util.*;
// class Recursion2{
//     public static void main(String args[]){
//         String str = "hello";
//         Stack<Character> stack = new Stack<>();
//         for(int i=0;i<str.length();i++){
//             stack.push(str.charAt(i));
//         }
//         while(!stack.isEmpty()){
//             System.out.println(stack.pop());
//         }
//     }
// }

// import java.util.*;
// class Recursion2{
//     public static void main(String args[]){
//         Queue<Integer> q = new LinkedList<>();
//         q.add(10);
//         q.add(20);
//         q.add(30);
//         System.out.print(q.remove());
//         System.out.print(q.remove());
//         System.out.println(q.peek());
//     }
// }


