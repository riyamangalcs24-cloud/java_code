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

// 24.	Write a Java program to insert an element in an array.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n+1];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int pos = sc.nextInt();
//         int element = sc.nextInt();
//         for(int i=n;i>pos;i--){
//             arr[i] = arr[i-1];
//         }
//         arr[pos] = element;
//         for(int i=0;i<n;i++){
//         System.out.print(arr[i]+" ");
//         }
//     }
// }
// 25.	Write a Java program to delete an element from an array at specified position.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int pos = sc.nextInt();
//         for(int i=pos;i<n-1;i++){
//             arr[i] = arr[i+1];
//         }
//         for(int i=0;i<n-1;i++){
//             System.out.println(arr[i]);
//         }

//     }
// }

// 26.	Write a Java program to count frequency of each element in an array.

// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
        
//         int freq[] = new freq[10];
//         for(int i=0;i<n;i++){
//             char ch = 
//         }
//     }
// }


// 27 27.	Write a Java program to print all unique elements in the array.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i = 0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             if(arr[i] != arr[i+1]){
//                 System.out.println(arr[i]);
//             }
            
//         }
//         System.out.println(arr[arr.length-1]);
//     }
// }

// 28.	Write a Java program to count total number of duplicate elements in an array.

// 29 29.	Write a Java program to delete all duplicate elements from an array.
// 30.	Write a Java program to merge two array to third array.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr1[] = {1,2,3};
//         int arr2[] = {4,5,6};
//         for(int i:arr1){
//             System.out.print(i+" ");
//         }
//         for(int i:arr2){
//             System.out.print(i+" ");
//         }
//     }
// }


// 31.	Write a Java program to find reverse of an array.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {21,34,89,76,54};
//         for(int i=arr.length-1;i>=0;i--){
//             System.out.print(arr[i]+" ");
//         }
//     }
// }

// 32.	Write a Java program to search an element in an array.
// import java.util.Scanner;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {12,23,45,6,8};
//         int target = 6;
//         int i;
//         for(i=0;i<arr.length;i++){
//             if(target == arr[i]){
//                 System.out.println(i);
//                 break;
//             }
//         }
//         if(i == arr.length){
//             System.out.println("ELMENT NOT FOUNd");
//         }
//     }
// }

// 33.	Write a Java program to sort array elements in ascending or descending order.

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         Integer arr[] = {1,2,3,5,4};
//         Arrays.sort(arr);
//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }

//         Arrays.sort(arr,Collections.reverseOrder());
//         for(int i=0;i<arr.length;i++){

//             System.out.println(arr[i]);
//         }
//     }
// }

// 37.	Write a Java program to compare two strings.

// 38.	Write a Java program to toggle case of each character of a string.
// 39.	Write a Java program to count total number of words in a string.

// 40.	Write a Java program to find reverse of a string.
// class Mid{
//     public static void main(String args[]){
//         String s = "haa";
//         String reverse = "";
//         for(int i=s.length()-1;i>=0;i--){
//             reverse += s.charAt(i);
//         }
//             System.out.println(reverse);

//     }
// }

// 41.	Write a Java program to check whether a string is palindrome or not.
// 42.	Write a Java program to reverse order of words in a given string.
// 43.	Write a Java program to search all occurrences of a character in given string.
// 44.	Write a Java program to count occurrences of a character in given string.
// 45.	Write a Java program to find highest frequency character in a string.
// 46.	Write a Java program to find lowest frequency character in a string


// import java.util.Scanner;
// class Mid{
//     void isVowel(char ch){
//         if(ch == 'a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
//             System.out.println("VOWEL");
//         } else {
//             System.out.println("CONSONANT");
//         }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         Mid a = new Mid();
//         char ch = sc.next().charAt(0);
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         ArrayList<Integer> list = new ArrayList<>(Arrays.stream(arr).boxed().toList());
//         Collections.sort(list);
//         System.out.println(list);
//     }
// }


// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int first = Integer.MIN_VALUE , second = Integer.MIN_VALUE;
//         for(int i=0;i<n;i++){
//             if(arr[i] > first){
//                 second = first;
//                 first = arr[i];
//             } if(arr[i] > second && arr[i] != first){
//                 second = arr[i];
//             }
//         }
//         System.out.println(second);
//     }
// }


// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int even  = 0;
//         int odd = 0;
//         for(int i=0;i<n;i++){
//             if(arr[i] % 2 == 0){
//                 even++;
//             } else{
//                 odd++;
//             }
//         }
//         System.out.println(even);
//         System.out.println(odd);
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         // String rev = "";
//         // for(int i=str.length()-1;i>=0;i--){
//         //     rev += str.charAt(i);
//         // }
//         // System.out.println(rev);
//         StringBuffer sr = new StringBuffer(str);
//         sr.reverse();
//         System.out.println(sr);
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         // StringBuffer sb = new StringBuffer(str);
//         // String rev = sb.reverse().toString();
//         // if(str.equals(rev)){
//         //     System.out.println("PALINDRomE");
//         // } else{
//         //     System.out.println("NOT");
//         // }
//         String str1 = str.toUpperCase();
//         String str2 = str.toLowerCase();
//         System.out.println(str1+" "+str2);
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int v = 0;
//         int c = 0;
//         str = str.toLowerCase();
//         for(int i=0;i<str.length()-1;i++){
//             char ch = str.charAt(i);
//             if(ch >= 'a' && ch <= 'z'){
//                 if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' ch == 'u'){
//                     v++;
//                 } else{
//                     c++;
//                 }
//             } else{
//                 System.out.println("INVALID");
//             }
//             System.out.println(v);
//             System.out.println(c);
//         }
            
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str1 = sc.nextLine();
//         String str2 = sc.nextLine();
//         char a[] = str1.toCharArray();
//         char b[] = str2.toCharArray();
//         Arrays.sort(a);
//         Arrays.sort(b);
//         if(Arrays.equals(a,b)){
//             System.out.println("ANARGAM");
//         } else{
//             System.out.println("NOT ANARGAM");
//         }
//     } 
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         str.trim();
//         String[] word = str.split("\\s+");
//         System.out.println(word.length);
//     }
// }



// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         StringBuffer sb = new StringBuffer(str);
//         String rev = sb.reverse().toString();
//         if(str.equals(rev)){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int fact = 1;
//         while(n > 0){
//             int ld = n % 10;
//             fact *= ld;
//             n = n / 10;
//         }
//         System.out.println(fact);
//     }
// }

// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sq = (int) Math.sqrt(n);
//         if(sq * sq == n){
//             System.out.println("PERFECT SQUARE");
//         } else{
//             System.out.println("NOT");
//         }
//     }
// }


// import java.util.*;
// class Mid{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         int count = 0;
//         for(int i=0;i<n;i++){ 
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             if(arr[i] != 0){
//                 arr[count++] = arr[i];
//             }
//         }
//         while(count < n){
//             arr[count++] = 0;
//         }
//         for(int j=0;j<n;j++){
//             System.out.println(arr[j]);
//         }
//     }
// }


