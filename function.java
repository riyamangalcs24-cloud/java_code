
// import java.util.*;

// public class function{
//     public static void printName(String name){
//         System.out.println(name);
//         return;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String name = sc.next();
//         printName(name);
      
//     }
// }

// import java.util.*;
// public class function{
//     public static int add(int a , int b){
//         return a*b;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int sum = add(a,  b);
//         System.out.println(sum);
//     }
// }


// import java.util.*;
// public class function{
//     public static void fact(int n){
//         int fact = 1;
//         for(int i=1;i<=n;i++){
//             fact *= i;
        
//         System.out.println(fact);
//         }
//         return;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         fact(n);
//     }
// }


//1
// import java.util.*;
// public class function{
//     public static void avg(int a , int b, int c){
//         int avg = (a+b+c) / 3;
//         System.out.println(avg);
//         return;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         avg(a,b,c);
//     }
// }

// 2
// import java.util.*;
// public class function{
//     public static int add (int n){
//         int sum = 0;
//         for(int i=1;i<=n;i++){
//             if(i % 2 != 0)
//                 sum += i;
            

//         }
//         return sum;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(add (n));
//     }
// }
//

// 3
// import java.util.*;
// public class function{
//     public static void  find(int a, int b){
//         if(a > b){
//             System.out.println("a is greater :"+a);
//         }
//         else{
//             System.out.println("b is greater :"+ b);
//         }
//     }
// public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
//     int a = sc.nextInt();
//     int b = sc.nextInt();
//     find(a,b);
// }
// }

//4


// import java.util.*;
// public class function{
//     public static void area(int r){
//        double cir = 2 * 3.14 * r;
//        System.out.println(cir);
//        return;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int r = sc.nextInt();
//         area(r);
//     }
// }


// 5

// import java.util.*;
// public class function{
//     public static void vote(int age){
//        if(age > 18){
//         System.out.println("eligible");
//        }
//        else{
//         System.out.println("not eligible");
//        }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int age = sc.nextInt();
//        vote(age);
//     }
// }

// 6
// public class function{
// public static void main(String args[]){
//     do{
//         System.out.println("yutfg");

//     }
//     while(true);
// }
// }

//  7
// import java.util.*;
// public class function{
//     public static void main(String args[]){
//         int p =0,n=0,z=0;
//         Scanner sc = new Scanner(System.in);
//         int input = sc.nextInt();
//         while(input == 1){
//             System.out.println("enter a no");  // checkp,n,o;
//             int num = sc.nextInt();
//             if(num > 0){
//                 p++;
//             }else if(num < 0){
//                 n++;
//             }
//             else{
//                 z++;
//             }
        
//         System.out.println("positive =" + p);
//         System.out.println("negative ="+n);
//         System.out.println("zeros =" + z);
//         }
//     }
// }

//8
// import java.util.*;
// public class function{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int x = sc.nextInt();
//         int n = sc.nextInt();
//         int result = 1;
//         for(int i=1;i<=n;i++){
//             result = result * x;
//         }
//         System.out.println(result);
//     }

// }

// //9
// import java.util.*;
// public class function{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n1 = sc.nextInt();
//         int n2 = sc.nextInt();
//         while(n1 != n2){
//             if(n1 > n2){
//                 n1 = n1 - n2;
//             }
//             else{
//                 n2 = n2 - n1;
//             }
//         }
//         System.out.println(n2);
//     }
// }


// 10
// import java.util.*;
// public class function{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a = 0, b =1;
//         for(int i=1;i<=n;i++){
//             System.out.print(a+" ");
//             int temp = a+b;
//             a = b;
//             b = temp;
//         }
//     }
// }