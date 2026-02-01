// RECTANGLE
// public class pattern{
//     public static void main(String args[]){
//         for(int i=1;i<=5;i++){ // rows
//             for(int j=1;j<=4;j++){ // columbs 
//             System.out.print("*");
//             }
//             System.out.print("\n");
//         }
//     }
// }

// // HOLLOW RECTANGLE => inner side empty ho
// import java.util.*;
// public class pattern{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int m = sc.nextInt();
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=m;j++){
//                 if(i == 1 || j==1 || i == n|| j== m){
//                 System.out.print("*");
//                 }
//                 else{
//                     System.out.print(" ");
//                 }
//             }
//             System.out.print("\n");
//         }
//     }
// }


// HALF PYRAMID
// public class pattern{
//     public static void main(String args[]){
//         for(int i=1;i<=4;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.print("\n");
//         }
//     }
// }

// public class pattern{
// public static void main(String args[]){
//     for(int i=4;i>=1;i--){
//         for(int j=1;j<=i;j++){
//             System.out.print("*");
//         }
//         System.out.print("\n");
//     }
// }
// }

// import java.util.*;
// public class pattern{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int m = sc.nextInt();
       
//         for(int i=1;i<=m;i++){
//             // inner loop
//             for(int j=1;j<=m-i;j++){
//                 System.out.print(" ");

//             }
//             for(int j = 1;j<=i;j++){
//                 System.out.print("*");
//             }
        
//         System.out.print("\n");
//         }
//     }
// }


// class pattern {
//     public static void main(String args[]){
//         int n = 4;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j+" ");
//             }
//             System.out.print("\n");
//         }
//     }
// }


// public class pattern{
//     public static void main(String args[]){
//         int n = 5;
//        for(int i=1;i<=n;i++){
//         for(int j=1;j<=(n-i+1);j++){
//             System.out.print(j);
//         }
//         System.out.print("\n");
//        }
//     }
// }


// public class pattern{
//     public static void main(String args[]){
//         int n = 5;
//         int number = 1;
//        for(int i=1;i<=n;i++){
//         for(int j=1;j<=i;j++){
//             System.out.print(number+" ");
//             number++;
           
//         }
//         System.out.println();
//        }
//     }
// }



// class pattern{
//     public static void main(String args[]){
//         int n = 5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 int sum = (i + j);
//                 if(sum % 2 == 0){
//                     System.out.print("1  ");
//                 }
//                 else{
//                     System.out.print("0");
//                 }
//             }
//             System.out.println();
//         }

//     }
// }

// // BUTTERFLY PATTERN
// import java.util.*;
// public class pattern{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         // FIRST HALF 
//         for(int i=1;i<=n;i++){
//             // fist part
//               for(int j=1;j<=i;j++){
//                 System.out.print("*");
//               }
//               int spaces = 2*(n-i);
//               for(int j=1;j<=spaces;j++){
//                 System.out.print(" ");
//               }
//               // 2 part
//               for(int j=1; j<=i ; j++){
//                 System.out.print("*");
//               }
//               System.out.println();
//         }
//         for(int i=n;i>=1;i--){
//             for(int j=1 ; j<=i;j++){
//                 System.out.print("*");
//             }
//             int spaces = 2*(n-i);
//             for(int j=1;j<=spaces;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//                   }
//     }
// }

// SOLID RHOMBOUS

// public class pattern{
//     public static void main(String args[]){
//         for(int i=1;i<=5;i++){
//             for(int j=1;j<=5-i;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=5;j++){
//                 System.out.print("*");
//             }
//             System.out.println();

//         }
//         }
// }

// public class pattern{
//     public static void main(String args[]){
//         int n = 5;
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=n-i;j++){
//                 System.out.print(" ");
//             }
//             for(int j=1;j<=i;j++){
//                 System.out.print(i+" ");
//             }
//             System.out.println();
//         }
//     }
// }