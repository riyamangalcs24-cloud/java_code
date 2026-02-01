// 1 => create a class info
// class Assigment{
//     void displayInfo(){
//         System.out.println("Name : Aman Sharma " );
//         System.out.println("Age : 16" );
//         System.out.println("GRADE:10");
//     }
//     public static void main(String args[]){
//         Assigment g = new Assigment();
//         g.displayInfo();
//     }
// }

// 2 
// import java.util.Scanner;
// class Assignment{
//     int addNumber(int a , int b){
//         return a + b;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("ENter a number");
//         int n1 = sc.nextInt();
//         System.out.println("ENTER a number");
//         int n2 = sc.nextInt();
//         Assignment cal = new Assignment();
//         int result = cal.addNumber(n1,n2);
//         System.out.println(result);
//     }
// }


//3
// class Assignment{
//     void greet(){
//         System.out.println("HELLO , RIYA! Welcome to java progrmming");
//     }
//     public static void main(String args[]){
//         Assignment g = new Assignment();
//         g.greet();
//     }
// }


// 4 =>
// class Assignment{
//     double pi = 3.14;
//     void calArea(double radius){
//         double area = pi*radius * radius;
//         System.out.println(area);
//     }
//     public static void main(String args[]){
//          Assignment g = new Assignment();
//          g.calArea(7);
//     }
// }

// 5 
// class Assignment{
//     void calInterest() {
//         double p = 1000;
//         double t = 2;
//         double r = 5;
//         double si = (p*r*t) / 100;
//         System.out.println(si);
//     }
//     public static void main(String args[]){
//         Assignment g = new Assignment();
//         g.calInterest();
//     }
// }

// import java.util.Scanner;
// class Assignment{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int copy = n;
//         int reverse = 0;
//         while(n > 0){
//             int ld = (n % 10);
//             reverse = reverse*10 + ld;
//             n = n / 10;
//         }
//         n = copy;
//         if(n == reverse){
//             System.out.println("PALINDRME"); 
//         } else{
//             System.out.println("NOT PALINdrome");
//         }
//     }
// }

// // ARMSTRONG
// import java.util.Scanner;
// class Assignment{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int copy = n;
//         int sum = 0;
//         while(n > 0){
//             int ld = n % 10;
//             sum += Math.pow(ld,4);
//             n = n / 10;
//         }
//         n = copy;
//         System.out.println(n == sum);
//     }
// }

// prime
// class Assignment{
//     public static void main(String args[]){
//         int n = 6;
//         int flag = 1;
//         for(int i=2;i<=n/2;i++){
//             if(n % i == 0){
//                 flag = 0;
//                 break;
//             }
//         }
//         if(flag == 1){
//             System.out.println("PRIME");
//         } else{
//             System.out.println("NOT PRIME");
//         }
//     }
// }


// fibonnaci series
// import java.util.*;
// class Assignment{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a = 0, b = 1;
//         for(int i=0;i<n;i++){
//             System.out.print(a+" ");
//             int temp = a+b;
//             a = b;
//             b = temp;
//         }
        
//     }
// }


