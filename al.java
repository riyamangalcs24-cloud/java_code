// 10
// import java.util.Scanner;

// public class al {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String str1 = sc.nextLine();
//         String[] str2 = str1.split(" ");
//         System.out.println(str2.length);
//     }
// }

// 11

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String copy = str;
//         String rev = "";

//         for(int i=str.length()-1;i>=0;i--){
//             rev += str.charAt(i);
//         }
//         if(rev.equals(copy)){
//             System.out.println("PALINDROME");
//         }  else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.Scanner;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String[] s2 = str.split(" ");
//         for(int i=s2.length-1;i>=0;i--){
//             System.out.print(s2[i]+" ");
//         }
//     }
// }


// import java.util.Scanner;

// public class Ques_11
// {
//     public static void main(String[] args)
//     {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a string: ");
//         String str = sc.nextLine();

//         StringBuilder sb = new StringBuilder(str);
//         String reversed = sb.reverse().toString();
//         System.out.println("Reversed string: " + reversed);
//             }
//         }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         StringBuilder sb = new StringBuilder(str);
//         String reversed = sb.reverse().toString();
//         System.out.println(reversed);
//         if(str.equals(reversed)){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s1 = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         int index = s1.indexOf(ch);
//         if(index != -1){
//             System.out.println(index);
//         }  
//         else{
//             System.out.println("CHARACTER NOT FOUND");
//         }     
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         int index = s.lastIndexOf(ch);
//         if(index != -1){
//             System.out.println(index);
//         } else{
//             System.out.println("NOT FOUND");
//         }
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         int count = 0;
//         for(int i=0;i<s.length();i++){
//             if(s.charAt(i) == ch){
//                 count++;
//             }
//         }
//         System.out.println(count);
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         boolean flag = false;
//         System.out.println("OCCURENCE AT IDX "+ch);
//         for(int i=0;i<s.length();i++){
//             if(s.charAt(i) == ch){
//                 System.out.println(i);
//                 flag = true;
//             } 
//         } 
//     }
// }


// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int freq[] = new int[256];
//         for(int i=0;i<str.length();i++){
//             freq[str.charAt(i)]++;
//         }
//         int max = -1;
//         char result = ' ';
//         for(int i=0;i<256;i++){
//             if(freq[i] > max){
//                 max = freq[i];
//                 result = (char)i;
//             }
//         }
//         System.out.println(result);
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int freq[] = new int[256];
//         for(int i=0;i<str.length();i++){
//             freq[str.charAt(i)]++;
//         }
//         int min = Integer.MAX_VALUE;
//         char result = ' ';
//         for(int i=0;i<256;i++){
//             if(freq[i]!=0&&freq[i] < min){
//                 min = freq[i];
//                 result =(char)i;
//             }
//         }
//         System.out.println(result);
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int freq[] = new int[256];
//         for(int i=0;i<str.length();i++){
//             freq[str.charAt(i)]++;
//         }

//         for(int i=0;i<256;i++){
//             if(freq[i] != 0){
//                 System.out.println((char)i+"=>"+freq[i]);
//             }
//         }
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         int index = str.indexOf(ch);
//         StringBuffer sb = new StringBuffer(str);
//         if(index != -1){
//             sb.deleteCharAt(index);
//             System.out.println(sb);
//         } else{
//             System.out.println("invalid");
//         }
//     } 
// }


// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         int index = str.lastIndexOf(ch);
//         StringBuffer sb = new StringBuffer(str);
//         if(index != -1){
//             sb.deleteCharAt(index);
//             System.out.println(sb);
//         } else{
//             System.out.println("invalid");
//         }
//     }
// }


// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         char ch = sc.next().charAt(0);
//         String result = str.replace(String.ValueOf(ch),"");
//         System.out.println(result);
//     }
// }

// 17
// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s1 = "hellllo";
//         String s2 = " ";
//         for(int i=0;i<s1.length();i++){
//             char ch = s1.charAt(i);
//             if(s2.contains(String.valueOf(ch))){
//                 continue;
//             } else{
//                 s2 = s2 + ch;
//             }
//         }
//         System.out.println(s2);
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s1 = sc.nextLine();
//         String s2 = "";
//         for(int i=0;i<s1.length();i++){
//             char ch = s1.charAt(i);
//             if(ch >= 'A' ; i <= 'Z';ch++){
//                 s2 = s2 + (char)(ch+32);
//             } else if(ch >= 'a' ; ch <= 'Z';ch++){
//                 s2 = s2 + (char)(ch-32)
//             } else{
//                 s2= s2 + ch;
//             }
//         }
//         System.out.println(s2);
//     }
// }


// frequency important qyestion
// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         String s = "ababajasbshgjs";
//         int[] a = new int[26];
//         for(int i=0;i<s.length();i++){
//             char ch = s.charAt(i);
//             a[ch-97]++;
//         }
//         for(int i=0;i<26;i++){
//             if(a[i] > 1){
//                 System.out.println((char)(i+97)+" ="+a[i]);
//             }
//         }
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String word = sc.nextLine();
//         int index = str.indexOf(word);
//         if(index != -1){
//         System.out.println(word+"="+index);
//         } else{
//             System.out.println("INVALID");
//         }
//     }
// }


// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String word = sc.nextLine();
//         int index = str.lastIndexOf(word);
//         if(index != -1){
//             System.out.println(word+" -> " + index);
//         } else{
//             System.out.println("INVALId");
//         }
//     }
// }


// import java.util.Scanner;
// class al{
//     public static boolean isPrime(int num){
//         if(num <= 1){
//             return false;
//         } 
//         for(int i=2;i<=Math.sqrt(num);i++){
//             if(num % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         al a = new al();
//         if(a.isPrime(n)){
//             System.out.println("PRIME");
//         } else{
//             System.out.println("not peimr");
//         }
//     }
// }

// import java.util.Scanner;
// class al{
//     public static boolean isPrime(int num){
//         if(num <= 1){
//             return false;
//         }
//         for(int i=2;i<=Math.sqrt(num);i++){
//             if(num % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         al a = new al();
//         for(int i=2;i<=n;i++){
//             if(isPrime(i)){
//                 System.out.println(i);
//             }
//         }
//     }
// }


// import java.util.Scanner;
// class al{
//     public static boolean isArmstrong(int num){
//         int original = num;
//         int digit = String.valueOf(num).length();
//         int sum = 0;
//         while(num > 0){
//             int ld = num%10;
//             sum = sum + (int)Math.pow(ld,digit);
//             num = num / 10;
//         }
//         return sum == original;
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         if(isArmstrong(n)){
//             System.out.println("ARMSTRONG");
//         } else{
//             System.out.println("NOT ARMSTRONG");
//         }
        
//     }
// }

// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int base = sc.nextInt();
//         int exp = sc.nextInt();
//         long result = 1;
//         for(int i=1;i<=exp;i++){
//            result *= base;
//         }
//         System.out.println(result);
//     }
// }


// import java.util.Scanner;
// class al{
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
//             } else if(arr[i] > second && arr[i] != first){
//                     second = arr[i];
//             }
//         }
//         System.out.println(second+" ");
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         int even = 0;
//         int odd = 0;
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             if(arr[i] % 2 == 0){
//                 even++;
//             } else{
//                 odd++;
//             }
//         }
//         System.out.println("even "+even+" "+odd);
//     }
// }


// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr1[] ={1,2,3,4,5};
//         int arr2[] = new int[arr1.length];
//         for(int i=0;i<arr1.length;i++){
//             arr2[i] = arr1[i];
//         }
//         for(int i=0;i<arr2.length;i++){
//             System.out.println(arr2[i]);
//         }
//     }
// }

// 

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a = 0;
//         int b = 1;
//         for(int i=0;i<=n;i++){
//             System.out.print(a+" ");
//             int temp = a+b;
//             a = b;
//             b = temp;
//         }
//     }
// }


// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int base = sc.nextInt();
//         int exp = sc.nextInt();
//         long result = 1;
//         for(int i=1;i<=exp;i++){
//             result = result * base;
//         }
//         System.out.println(result);
//     }
// }

// import java.util.Scanner;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         String reverse = "";
//         for(int i=str.length()-1;i>=0;i--){
//             reverse += str.charAt(i);
//         }
//         if(str.equals(reverse)){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         Map<String,Integer> map = new HashMap<>();
        
//     }
// }


// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         HashSet<Integer> set = new HashSet<>();
//         while(n > 0){
//             set.add(n % 10);
//             n /= 10;
//         }
//         System.out.println(set.size());
//     }
// }

// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         HashSet<Integer> set = new HashSet<>();
//         HashSet<Integer> dup = new HashSet<>();
//         while(n > 0){
//             int ld = n % 10;
//             if(!set.add(ld)){
//                 dup.add(ld);
//             }
//             n = n / 10;
//         }
//         set.removeAll(dup);
//         System.out.println(set.size());
//     }
// }

// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         while(n > 9){
//             int sum = 0;
//             while(n > 0){
//                 int ld = n % 10;
//                 sum += ld;
//                 n = n / 10;
//             }
//             n = sum;
//         }
//         System.out.println(n);
//     }
// }

//         int count = 0;
//         int num = 1;
//         while(count < input1){
//             num++;
//             boolean flag = false;
//             for(int i=2;i<=Math.sqrt(num);i++){
//                 if(num % i == 0){
//                     flag = true;
//                     break;
//                 }
//             }
//             if(flag == false){
//                 count++;
//             }
//         }
//         return num;
// 	}
// }


//         String s[] = input1.split(" ");
//         int sum = 0;
//         int n = 0;
//         for(int i=0;i<s.length;i++){
//             sum += s[i].length();
//         }
//         if(sum < 10){
//             return sum;
//         }
//         while(sum > 9){
//             n = sum;
//             sum = 0; 
//             while(n > 0){
//                 sum += n % 10;
//                 n /= 10;
//             }
//         }
//         return sum;

// 	
// 


// import java.util.*;
// class al{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         StringBuffer sb = new StringBuffer(str);
//         String original = str;
//         String reverse = sb.reverse().toString().toLowerCase();
//         if(original.equals(reverse)){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT");
//         }
//     }
// }

