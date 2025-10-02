//1.	Write a Java program to check whether character is an alphabet or not using conditional operator.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char ch = sc.next().charAt(0);
//         String result = ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) ? "alphabet" : "not alphabet";
//         System.out.println(ch+" is "+result);
//     }
// }

//2.	Write a Java program to input any alphabet and check whether it is vowel or consonant.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char ch = sc.next().charAt(0);
//         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
//             System.out.println("VOWEL");
//         } else{
//             System.out.println("CONSONENT");
//         }
//     }
// }

//3.	Write a Java program to input any character and check whether it is alphabet, digit or special character.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char ch = sc.next().charAt(0);
//         ch = Character.toLowerCase(ch);
//         if(ch >= 'a' && ch <= 'z'){
//             System.out.println("APLHABET");
//         } else if(ch >= '0' && ch <= '9'){
//             System.out.println("DIGIT");
//         } else{
//             System.out.println("SPECIAL CHARACTER");
//         }
//     } 
// }

//4.	Write a Java program to input basic salary of an employee and calculate its Gross salary according to following:
//Basic Salary <= 10000 : HRA = 20%, DA = 80%
//Basic Salary <= 20000 : HRA = 25%, DA = 90%
//Basic Salary > 20000 : HRA = 30%, DA = 95

// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         double salary = sc.nextDouble();
//         double HRA , DA , gross;
//         if(salary <= 10000){
//             HRA = 0.20 * salary;
//             DA = 0.80 * salary;
//         } else if(salary <= 20000){
//             HRA = 0.25 * salary;
//             DA = 0.90 * salary;
//         } else{
//             HRA = 0.30 * salary;
//             DA = 0.95 * salary;
//         }
//         gross = salary + HRA + DA;
//         System.out.println("salary"+salary);
//         System.out.println("HRA "+HRA);
//         System.out.println("DA "+DA);
//         System.out.println("gross"+gross);
//     }
// }


//5.	Write a Java program to input electricity unit charges and calculate total electricity bill according to the given condition:
// For first 50 units Rs. 0.50/unit
// For next 100 units Rs. 0.75/unit
// For next 100 units Rs. 1.20/unit
// For unit above 250 Rs. 1.50/unit
// An additional surcharge of 20% is added to the bill

// 6.	Write a Java program to find sum of first and last digit of a number.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int lastDigit = (n % 10);
//         int first = n;
//         while(first > 10){
//             first /= 10;
//         }
//         int sum = lastDigit + first;
//         System.out.println(sum);
//     }
// }

// 7.	Write a Java program to swap first and last digits of a number.
// 8.	Write a Java program to calculate product of digits of a number.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int fact = 1;
//         while(n > 0){
//             int ld = (n % 10);
//             fact = fact * ld;
//             n = n / 10;
//         }
//         System.out.println(fact);
//     }
// }

// 9.	Write a Java program to check whether a number is palindrome or not.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int copy = n;
//         int reverse = 0;
//         while(n > 0){
//             int ld = (n % 10);
//             reverse = reverse*10+ld;
//             n = n / 10;
//         }
//         if(reverse == copy){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// 10.	Write a Java program to find frequency of each digit in a given integer.
// import java.util.Scanner;

// public class Mid {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();

//         int[] freq = new int[10]; 
//         int temp = num;

//         while (temp > 0) {
//             int digit = temp % 10;  
//             freq[digit]++;          
//             temp /= 10;            
//         }
//         System.out.println("Digit frequencies in " + num + ":");
//         for (int i = 0; i < 10; i++) {
//             if (freq[i] > 0) {
//                 System.out.println("Digit " + i + " -> " + freq[i] + " times");
//             }
//         }
//     }
// }


// 11.	Write a Java program to find all factors of a number.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         for(int i=1;i<=n;i++){
//             if(n % i == 0){
//                 System.out.println(i);
//             }
//         }
//     }
// }

// 12.	Write a Java program to calculate factorial of a number.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int fact = 1;
//         for(int i=1;i<=n;i++){
//             fact *= i;
//         }
//         System.out.println(fact);
//     }
// }

// 13.	Write a Java program to find HCF (GCD) of two numbers.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         while(b != 0){
//             int temp = b;
//             b = a%b;
//             a = temp;
//         }
//         System.out.println("hcf"+a);
//     }
// }

// 14.	Write a Java program to find LCM of two numbers.
// import java.util.Scanner;
// class Mid{
//     public static int findLcm(int m , int n){
//         while(n != 0){
//             int temp = n;
//             n = m%n;
//             m = temp;
//         }
//         return m;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int hcf = findLcm(a,b);
//         int lcm = (a*b)/hcf;
//         System.out.println(lcm);
//     }
// }

// 15.	Write a Java program to check whether a number is Prime number or not.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         boolean flag = true;
//         if(n <= 1){
//             flag = false;
//         } else{
//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n % i == 0){
//                 flag = false;
//                 break;
//             }
//         }
//         }
//         if(flag){
//             System.out.println("PRIME NUMBER");
//         } else{
//             System.out.println("NOT");
//         }
//     }
// }


// 16 => print all prime number

// import java.util.Scanner;
// class Mid{
//     public static boolean isPrime(int n){
//         if(n <= 1){
//             return false;
//         } else{
//             for(int i=2;i<=Math.sqrt(n);i++){
//                 if(n % i == 0){
//                     return false;
//                 }
//             }
//             return true;
//         }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         for(int i=2;i<=n;i++){
//             if(isPrime(i)){
//                 System.out.println(i+" ");
//             }
//         }
//     }
// }

// 17 => check armstrong 
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int digit = String.valueOf(n).length();
//         int copy = n;
//         int sum = 0;
//         while(n > 0){
//             int ld = n%10;
//             sum += Math.pow(ld,digit);
//             n = n / 10;
//         }
//         if(copy == sum){
//             System.out.println("ARMSTRONG");
//         } else{
//             System.out.println("NOT ARMSTRONG");
//         }
//     }
// }



// 18 => print armstrong
// import java.util.Scanner;
// class Mid{
//     public static boolean isArmstrong(int n){
//         int original =n;
//         int sum = 0;
//         int digit = String.valueOf(n).length();
//         while(n > 0){
//             int ld = (n % 10);
//             sum += Math.pow(ld,digit);
//             n = n / 10;
//         }
//         return sum == original;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         for(int i=1;i<=n;i++){
//             System.out.println(i);
//         }
//     }
// }

// 19 => perfect number
//20.	Write a Java program to print Fibonacci series up to n terms.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = 0;
//         int b = 1;
//         int n = sc.nextInt();
//         for(int i=0;i<n;i++){
//             System.out.print(a+" ");
//             int next = a+b;
//             a = b;
//             b = next;
//         }
//     }
// }


// 21.	Write a Java program to find sum of all array elements.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int sum = 0;
//         for(int i=0;i<n;i++){
//             sum += arr[i];
//         }
//         System.out.println(sum);
//     }
// }

// 22.	Write a Java program to find maximum and minimum element in an array.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int max = Integer.MIN_VALUE;
//         int min = Integer.MAX_VALUE;
//         for(int i=0;i<n;i++){
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }
//         System.out.println(max);
//         for(int i=0;i<n;i++){
//             if(arr[i] < min){
//                 min = arr[i];
//             }
//         }
//         System.out.println(min);
//     }
// }



// 23 => second largest elemnt
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {97,34,78,65,90,54};
//         int first = Integer.MIN_VALUE,second = Integer.MIN_VALUE;
//         for(int i=0;i<arr.length;i++){
//             if(arr[i] > first){
//                 second = first;
//                 first = arr[i];
//             } else if(arr [i] > second && arr[i] != first){
//                 second = arr[i];
//             }
//         }
//         System.out.println(second);
//     }
// }
