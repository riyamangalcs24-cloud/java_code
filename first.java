

// import java.util.Scanner;
// class first{
//         public static void main(String args[]){
//                 for(char i=96;i<=122;i++){
//                         System.out.println(i);
//                 }
//         }
// }

//         public static void main(String args[]){
//                 int n = 1234;
//                 int temp = n % 10;
//                 while(n >= 10){
//                         n = n / 10;
//                 }
//                 System.out.println("last digit " + temp);
//                 System.out.println(n);
//                 System.out.println(temp+n);

//         }
// }


// import java.util.Scanner;
// class first{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n = sc.nextInt();
//                 int sum = 1;
//                 while(n > 0){
//                         int ld = (n % 10);
//                         sum *= ld;
//                         n = n / 10;
//                 }
//                 System.out.println(sum);
//         }
// }


// import java.util.Scanner;
// class first{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n = sc.nextInt();
//                 int copy = n;
//                 int reverse = 0;
//                 while(n > 0){
//                         int ld = (n % 10);
//                         reverse = reverse*10+ld;
//                         n = n / 10;
//                 }
//                 System.out.println(reverse == copy);
//         }
// }

// import java.util.Scanner;
// class first{
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//         }
// }

// import java.util.Scanner;
// class first{
//         void mul(double a , double b){
//                 double result = (a*b);
//                 System.out.println(result);
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 double n1 = sc.nextDouble();
//                 double n2 = sc.nextDouble();
//                 first g = new first();
//                 g.mul(5,5);
//         }
// }

// import java.util.Scanner;
// class first{
//         void findgreater(int n1,int n2){
//                 if(n1 > n2){
//                         System.out.println(n1);
//                 }
//                 else{
//                         System.out.println(n2);
//                 }
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int a = sc.nextInt();
//                 int b = sc.nextInt();
//                 first g = new first();
//                 g.findgreater(a,b);
//         }
// }

// import java.util.Scanner;
// class first{
//         static void check(int n){
//                 if(n % 2 == 0){
//                         System.out.println("EVEN");
//                 } else{
//                         System.out.println("ODD");
//                 }
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int a = sc.nextInt();
//                 check(a);

//         }
// }

// import java.util.Scanner;
// class first{
//         void leap(int n){
//                 if(n % 4 == 0 || n % 400 == 0 && n % 100 != 0){
//                         System.out.println("LEAP YEAR");
//                 } else{
//                         System.out.println("NOT LEAP YEAR");
//                 }
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int year = sc.nextInt();
//                 first g = new first();
//                 g.leap(year);
//         }
// }

// import java.util.Scanner;
// class first{
//         void check(char ch){
//                 if(ch >= 'a' && ch <= 'z'){
//                         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
//                                 System.out.println("VOWEL");
//                         } else{
//                                 System.out.println("CONSONAMT");
//                         }
//                 } else{
//                         System.out.println("INVALId");
//                 }
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 char a = sc.next().charAt(0);
//                 first g = new first();
//                 g.check(a);
//         }
// }

// import java.util.Scanner;
// class first{
//         static void cal(int a,char o , int b){
//                 switch(o){
//                         case '+' : System.out.println(a+b);
//                         break;
//                         case '-' : System.out.println(a-b);
//                         break;
//                         case '*' : System.out.println(a*b);
//                         break;
//                         case '/' : System.out.println(a/b);
//                         break;
//                         default: System.out.println("INVALID");
//                 }
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n1 = sc.nextInt();
//                 char opr = sc.next().charAt(0);
//                 int n2 = sc.nextInt();
//                 cal(n1,opr,n2);
//         }
// }

// _________________________________________   GCD ________________________________________
// import java.util.*;
// class first{
//         int gcf(int a, int b){
//                 while(b != 0){
//                         int temp = b;
//                         b = a%b;
//                         a = temp;
//                 }
//                 return a;
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n1 = sc.nextInt();
//                 int n2 = sc.nextInt();

//                 first g = new first();
//                 int k = g.gcf(n1,n2);
//                 System.out.println(k);
//         }
// }

// _________________________________________________ LCM ___________________________________________________
// import java.util.Scanner;
// class first{
//         int gcf(int a, int b){
//                 while(b != 0){
//                         int temp = b;
//                         b = a%b;
//                         a = temp;
//                 }
//                 return a;
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n1 = sc.nextInt();
//                 int n2 = sc.nextInt();

//                 first g = new first();
//                 int k = g.gcf(n1,n2);
//                 int lcm = (n1*n2) / k;
//                 System.out.println(lcm);
//         }
// }

// ________________________________________ chevk prime ________________________________________________________________

// import java.util.Scanner;
// class first{
//                 void checkPrime(int n){
//                         int flag = 1;
//                         for(int i=2;i<=n/2;i++){
//                                 if(n % i == 0){
//                                         flag = 0;
//                                         break;
//                                 }
//                         }
//                         if(flag == 1){
//                                 System.out.println("PRIME NUMBER");
//                         } else{
//                                 System.out.println("NOT PRIME");
//                         }
//                 }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int a = sc.nextInt();
//                 first s = new first();
//                 s.checkPrime(a);

//         }
// }


//   ______________________________________ check palindrome ___________________________

// import java.util.Scanner;
// class first{
//         boolean checkPalindrome(int n){
//                 int orginal = n;
//                 int reverse = 0;
//                 while(n > 0){
//                         int ld = (n % 10);
//                         reverse = reverse*10 + ld;
//                         n = n / 10;
//                 }
//                 return orginal == reverse;

//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int a = sc.nextInt();
//                 first s = new first();
//                 if(s.checkPalindrome(a)){
//                         System.out.println("PALINDROME");
//                 } else{
//                         System.out.println("NOT PALINDROME");
//                 }
                

//         }
// }




// _______________________________________ fibonnaci serires ____________________________________

// import java.util.Scanner;
// class first{
//         void fibonnaci(int j){
//                 int a = 0;
//                 int b = 1;
//                 for(int i=0;i<j;i++){
//                         System.out.print(a+" ");
//                         int temp = a+b;
//                         a = b;
//                         b = temp;
//                 }

//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n = sc.nextInt();
//                 first g = new first();
//                 g.fibonnaci(n);

//         }
// }


//  ________________________________ ARMSTRONG NUMBER ______________________________
// import java.util.Scanner;
// class first{
//         boolean isArmstrong(int n){
//                 int original = n;
//                 int digit = String.valueOf(n).length();
//                 int sum = 0;
//                 while(n > 0){
//                         int ld = (n % 10);
//                         sum += Math.pow(ld,digit);
//                         n = n / 10;
//                 }
//                 return sum == original;
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int a = sc.nextInt();
//                 first g = new first();
//                 if(g.isArmstrong(a)){
//                         System.out.println("ARMSTRONG");
//                 } else{
//                         System.out.println("NOT ARMSTROOG");
//                 }

//         }
// }

// find strong num


// class first{
//     boolean isArmstrong(int n){
//         int original = n;
//         int sum = 0;
//         int digit = String.valueOf(n).length();
//         while(n>0){
//             int ld = (n % 10);
//             sum += Math.pow(ld,digit);
//             n = n / 10;
//         }
//         return original == sum;
//     }
//     public static void main(String args[]){
//         int a = 1634;
//         first s = new first();
//         if(s.isArmstrong(a)){
//             System.out.println("ARMSTRONG");
//         } else{
//             System.out.println("NOT ARMSTROGN");
//         }
//     }
// // }

// import java.util.Scanner;
// class first{
//     static int factorial(int m){
//         int fact = 1;
//         for(int i=1;i<=m;i++){
//             fact *= i;
//         }
//         return fact;
//     }
//     static boolean isStrong(int n){
//         int sum = 0;
//         int original= n;
//         while(n > 0){
//             int ld = (n % 10);
//             sum += factorial(ld);
//             n = n / 10;
//         }
//         return sum == original;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int num = sc.nextInt();
//         if(isStrong(num)){
//             System.out.println("STRong");
//         } else{
//             System.out.println("NOT");
//         }
//     } 
// }

// import java.util.Scanner;
// class first{
//     boolean isPrime(int n){
//         int flag = 0;
//         for(int i=2;i<=n/2;i++){
//             if(n % i == 0){
//                 flag = 0;
//                 break;
//             }
//         }
//         return flag == 1;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         first g = new first();
//         if(g.isPrime(a)){
//             System.out.println("PRIME");
//         } else{
//             System.out.println("NOT PRIME");
//         }
 
//     }
// }


// import java.util.Scanner;
// class first{
//     boolean isPalindrome(int n){
//         int original = n;
//         int reverse = 0;
//         while(n > 0){
//             int ld = (n % 10);
//             reverse = reverse*10+ld;
//             n = n / 10;
//         }
//         return original == reverse;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         first g = new first();
//         if(g.isPalindrome(a)){
//             System.out.println("PAINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.Scanner;
// class  first{
//     boolean isPalindrome(int n){
//         int original = n;
//         int reverse = 0;
//         while(n > 0){
//             int ld = (n%10);
//             reverse = reverse*10+ld;
//             n = n / 10;
//         }
//         return original == reverse;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         first g = new first();
//         if(g.ispalindrome(a)){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.Scanner;
// class first{
//     public static boolean isNeon(int n){
//         int square = n * n;
//         int sum = 0;
//         while(square > 0){
//             int ld = square % 10;
//             sum += ld;
//             square /= 10;
//         }
//         return sum == n;

//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         if(isNeon(n)){
//             System.out.println("NEON NUMBER");
//         } else{
//             System.out.println("NOT");
//         }
//     }
// }



// import java.util.Scanner;

// class MirrorInverse {
//     // Method to check Mirror Inverse
//     public static boolean isMirrorInverse(int arr[]) {
//         for (int i = 0; i < arr.length; i++) {
//             if (arr[arr[i]] != i) {
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.print("Enter size of array: ");
//         int n = sc.nextInt();

//         int arr[] = new int[n];
//         System.out.println("Enter array elements:");
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }

//         if (isMirrorInverse(arr)) {
//             System.out.println("The array is Mirror Inverse.");
//         } else {
//             System.out.println("The array is NOT Mirror Inverse.");
//         }
//     }
// }


// import java.util.Scanner;
// class first{
//     public static int countDigit(int a, int b){
        
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//     }
// }

// // import java.util.Scanner;
// class Git{
//         public static void calculateGrade(int arr[]){
//                 int total = 0;
//                 for(int i=0;i<arr.length;i++){
//                         total += arr[i];
//                 }
//                 int avg = total / arr.length;
//                 if(avg > 90){
//                         System.out.println("GRADE A")
//                 }
//                 else if(avg > 75){
//                         System.out.println("GRADE B");
//                 } else if(avg > 60){
//                         System.out.println("GRADE C");
//                 } else {
//                         System.out.println("GRADE D");
//                 }
//                 System.out.println(total);
//                 System.out.println(avg);
//         }
//         public static void main(String args[]){
//                 Scanner sc = new Scanner(System.in);
//                 int n = 5;
//                 int arr[] = new int[];
//                 for(int i=0;i<n;i++){
//                         arr[i] = sc.nextInt();
//                 }
//                 calculateGrade(int arr[n]);
//         }
// }


// import java.util.Scanner;
// class first{
//     public static boolean isPrime(int n){
//         int flag = 1;
//         for(int i=2;i<=n/2;i++){
//             if(n % i == 0){
//                 flag = 0;
//                 break;
//             }
//         }
//         return flag == 1;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         first g = new first();
//         if(g.isPrime(a)){
//             System.out.println("PRIME");
//         } else{
//             System.out.println("NOT PRIME");
//         }
        
//     }
// }


