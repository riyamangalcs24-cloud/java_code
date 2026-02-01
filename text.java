// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list = new ArrayList<>();
//         for(int i=0;i<5;i++){
//             list.add(sc.nextInt());
//         }
//         int target = sc.nextInt();
//         int index = list.indexOf(target);
//         System.out.println(index);
//     }
// }

// import java.util.*;

// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list = new ArrayList<>();
//         for(int i=0;i<5;i++){
//             list.add(sc.nextInt());
//         }
//         int target = sc.nextInt();
//         int index = list.indexOf(target);
//         System.out.println(index);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         ArrayList<Integer> a = new ArrayList<>();
//         Scanner sc = new Scanner(System.in);
//         for(int i=0;i<5;i++){
//             a.add(sc.nextInt());
//         }
//         a.removeIf(num -> num % 2 == 0);
//         System.out.println(a);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         ArrayList<Integer> list = new ArrayList<>();
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         for(int i=0;i<5;i++){
//             list.add(sc.nextInt());
//         }
//         Collections.reverse(list);
//         System.out.println(list);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<Integer> list2 = new ArrayList<>();
//         for(int i=0;i<n;i++){
//             list1.add(sc.nextInt());
//         }
//         for(int i=0;i<n;i++){
//             list2.add(sc.nextInt());
//         }
//         if(list1.equals(list2)){
//             System.out.println("EQUAL");
//         } else{
//             System.out.println("NOT EQUAL");
//         }
//     }
// }


// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<Integer> list2= new ArrayList<>();
//         for(int i=0;i<n;i++){
//             list1.add(sc.nextInt());
//         }
//         for(int i=0;i<n;i++){
//             list2.add(sc.nextInt());
//         }
//         list1.removeAll(list2);
//         System.out.println(list1);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<Integer> list2= new ArrayList<>();
//         for(int i=0;i<n;i++){
//             list1.add(sc.nextInt());
//         }
//         for(int i=0;i<n;i++){
//             list2.add(sc.nextInt());
//         }
//         list1.retainAll(list2);
//         System.out.println(list1);
//     }
// }


// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list1 = new ArrayList<>();
//         for(int i=0;i<n;i++){
//             list1.add(sc.nextInt());
//         }
//         Collections.sort(list1);
//         System.out.println(list1);
//         System.out.println(list1.get(0));
//         System.out.println(list1.size()-1);
//     }
// }

// 10
// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list1 = new ArrayList<>();
//         for(int i=0;i<n;i++){
//             list1.add(sc.nextInt());
//         }
//         int k = sc.nextInt();
//         Collections.rotate(list1,k);
//         System.out.println(list1);
//     }
// }


// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         ArrayList<Integer> list1 = new ArrayList<>();
//         ArrayList<Integer> list2= new ArrayList<>();
//         for(int i=0;i<n;i++){
//             list1.add(sc.nextInt());
//         }
//         for(int i=0;i<n;i++){
//             list2.add(sc.nextInt());
//         }
//         list1.addAll(list2);
//         HashSet<Integer> set = new HashSet<>(list1);
//         ArrayList<Integer> merged = new ArrayList<>(set);
//         Collections.sort(merged);
//         System.out.println(merged);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         Integer arr[] = new Integer[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(arr));
//         System.out.println(list);
//         Collections.sort(list);
//         Collections.sort(list,Collections.reverseOrder());
//         System.out.println(list);

//     }
// }


// exam m aane vale question

// import java.util.Scanner;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         boolean flag = false;
//         if(n <= 1){
//             System.out.println("NOT PRIME");
//             return;
//         }
//         for(int i=2;i<=n/2;i++){
//             if(n % i == 0){
//                 flag = true;
//                 break;
//             }
//         }
//         System.out.println(flag == false?"prime":"not prime");
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a = 0;
//         int b = 1;
//         for(int i=a;i<n;i++){
//             System.out.print(a+" ");
//             int temp = a+b;
//             a = b;
//             b = temp;
//         }
//     }
// }

// import java.util.*;
// class text{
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

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum = 1;
//         while(n != 0){
//             int ld = n % 10;
//             sum *= ld;
//             n = n / 10;
//         }
//         System.out.println(sum+" ");
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int reverse = 0;
//         while(n != 0){
//             int ld = n % 10;
//             reverse = reverse*10+ld;
//             n = n / 10;
//         }
//         System.out.println(reverse);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int copy = n;
//         int reverse = 0;
//         while(n > 0){
//             int ld = n % 10;
//             reverse = reverse*10+ld;
//             n = n / 10;
//         }
//         n = copy;
//         if(n == reverse){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.Scanner;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int copy = n;
//         int digit = String.valueOf(n).length();
//         int sum = 0;
//         while(n > 0){
//             int ld = n % 10;
//             sum += Math.pow(ld,digit);
//             n = n / 10;
//         }
//         if(copy == sum){
//             System.out.println("ARMSTRONG");
//         } else{
//             System.out.println("NOT ARMSTRONg");
//         }
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         while(b != 0){
//             int temp = b;
//             b = a%b;
//             a = temp;
//         }
//         System.out.println(a);
//     }
// }

// import java.util.*;

// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int n1 = a;
//         int b = sc.nextInt();
//         int n2 = b;
//         while(b!=0){
//             int temp = b;
//             b = a%b;
//             a = temp;
//         }
//         int lcm = (n1 * n2) / a;
//         System.out.println(lcm);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int count = 0;
//         while(n > 0){
//             count++;
//             n = n / 10;
//         }
//         System.out.println(count);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum = 0;
//         for(int i=1;i<n;i++){
//             if(n%i==0){
//                 sum+=i;
//             }
//         }
//         System.out.println(sum == n);
//     }
// }


// import java.util.Scanner;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         if(n % 4 == 0 && n % 100 != 0 || n % 400 == 0){
//             System.out.println("LEAP YEAR");
//         } else{
//             System.out.println("NOT LEAP YEAR");
//         }
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         a = a^b;
//         b = a ^b;
//         a = a^b;
//         System.out.println(a+" ");
//         System.out.println(b+" ");
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n  = sc.nextInt();
//         int sum = 0;
//         for(int i=1;i<=n;i++){
//             sum += i;
//         }
//         System.out.println(sum);
//     }
// }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         a = a^b;
//         b = a ^b;
//         a = a^b;
//         System.out.println(a+" ");
//         System.out.println(b+" ");
//     }
// }    }

// import java.util.*;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int base = sc.nextInt();
//         int exp = sc.nextInt();
//         int res = sc.nextInt();
//         for(int i=1;i<=exp;i++){
//             res *= base;
//         }
//         System.out.println(res);
//     }
// }

// import java.util.Scanner;
// class text{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sq = n*n;
//         int sum = 0;
//         while(sq != 0){
//             int ld = sq%10;
//             sum += ld;
//             sq = sq  / 10;
//         }
//         System.out.println(sum == n?"neon":"non-neon");
//     }
// }

// import java.util.Scanner;

// class text {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int n = sc.nextInt();
//         int temp = n;  // store original number
//         int sum = 0;

//         while (n > 0) {
//             int r = n % 10;   // get last digit
//             int fact = 1;

//             // factorial of that digit
//             for (int i = 1; i <= r; i++) {
//                 fact *= i;
//             }

//             sum += fact;   // add factorial
//             n /= 10;       // remove last digit
//         }

//         if (sum == temp)
//             System.out.println("STRONG NUMBER");
//         else
//             System.out.println("NOT A STRONG NUMBER");
//     }
// }

1. Basic Array Operations
👉 Questions:


Take array input and print it


Find the sum / average of array elements


Find maximum / minimum element


Reverse an array


Count even / odd elements


🧠 Example:
int[] arr = {10, 20, 30, 40, 50};
int sum = 0;
for(int i=0; i<arr.length; i++)
    sum += arr[i];
System.out.println("Sum = " + sum);


🔹 2. Searching and Sorting
👉 Very common logic questions:


Linear Search


Binary Search


Bubble Sort


Selection Sort


🧠 Example (Linear Search):
int[] arr = {3, 8, 1, 9, 7};
int key = 9;
boolean found = false;

for(int i=0; i<arr.length; i++){
    if(arr[i] == key){
        found = true;
        break;
    }
}
System.out.println(found ? "Found" : "Not Found");


🔹 3. Duplicate / Frequency Questions


Count frequency of each element


Remove duplicates


Find first repeating or non-repeating element


🧠 Example:
int[] arr = {1, 2, 2, 3, 4, 4, 5};
System.out.print("Duplicates: ");
for(int i=0; i<arr.length; i++){
    for(int j=i+1; j<arr.length; j++){
        if(arr[i] == arr[j]){
            System.out.print(arr[i] + " ");
            break;
        }
    }
}


🔹 4. Special Patterns


Second largest number


Sum of even/odd index elements


Left rotate / right rotate array


Merge two arrays


🧠 Example (Second Largest):
int[] arr = {10, 25, 30, 5, 20};
int largest = arr[0], second = -1;

for(int i=1; i<arr.length; i++){
    if(arr[i] > largest){
        second = largest;
        largest = arr[i];
    } else if(arr[i] > second && arr[i] != largest){
        second = arr[i];
    }
}
System.out.println("Second Largest: " + second);


🔹 5. 2D Arrays (Matrix)
👉 Asked in slightly higher-level exams:


Sum of rows / columns


Transpose of matrix


Addition of two matrices


🧠 Example (Transpose):
int[][] a = {{1, 2, 3}, {4, 5, 6}};
int[][] t = new int[3][2];

for(int i=0; i<2; i++){
    for(int j=0; j<3; j++){
        t[j][i] = a[i][j];
    }
}


💬 Interview Tip
Common conceptual questions:


What is the default value of array elements?


What happens if you access out-of-bounds index?


Difference between arr.length and arr.length()?


Can array store different data types?


Difference between array and ArrayList?



⚡ Short Summary
TypeExamplesBasicSum, Avg, ReverseSearchingLinear, BinarySortingBubble, SelectionAdvancedDuplicate, Second Largest2DMatrix Sum, Transpose

Would you like me to give you 20 most asked array coding questions (with solutions) for your exam?
It’ll help you cover everything in one go.

➡ Very important after arrays — har exam me aata hai.

Typical questions:

Reverse a string

Check palindrome

Count vowels/consonants

Compare two strings (without using equals())

Frequency of characters

Remove spaces or special characters

dd Strings

Description: Do non-negative integer form ki strings di hain (e.g., "123", "4567"), unka sum bhi string me return karna hai. 
LeetCode

Hint: Use character by character addition, carry handle karo, string builder bana lo.

Rotate String

Description: Given two strings s aur goal, determine karo ki s ko kuch number of shifts (circular rotation) se goal me badla ja sakta hai ya nahi. 
LeetCode

Hint: Check karo goal.length() == s.length() ho, aur "s+s" me goal substring hai ya nahi — simple aur efficient.

Valid Anagram

Description: Do strings di hain, check karna hai ki ek string ka anagram dusri string hai ya nahi. (Characters same frequency me hone chahiye)

Hint: Use int array size 26 or HashMap for frequency, compare karo.

Longest Substring Without Repeating Characters

Description: Ek string di hai, uska longest substring find karo jisme koi character repeat na ho. 
LeetCode

Hint: Sliding window + HashMap/array for last seen index.

Valid Palindrome

Description: Ek string di hai, check karo agar only alphanumeric characters consider karke aur case-ignore karke palindrome hai ya nahi.

Hint: Two pointers (start, end) use karo, skip non-alphanumeric, compare lowercase.

🔧 How to Practice fo