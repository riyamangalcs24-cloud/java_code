//1 find max eelment
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];

//         for(int i=0;i<n;i++){
//            arr[i] = sc.nextInt();
//         }
//         int max =Integer.MIN_VALUE;
//         for(int i=0;i<n;i++){
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }
//         System.out.println(max);
//     }
// }

//  2 import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int nums[] = new int[n];
//         int even = 0;
//         int odd = 0;
//         for(int i=0;i<n;i++){
//             nums[i] = sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             if(nums[i] % 2 == 0){
//                 even++;
//             } else{
//                 odd++;
//             }
//         }
//         System.out.println("EVEN" + even);
//         System.out.println("odd" + odd);

//     }
// }


//  3 string reverse
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//          Scanner sc = new Scanner(System.in);
//     
//      String str = sc.nextLine();
//          String reverse = "";
//          for(int i = str.length()-1;i>=0;i--){
//             reverse += str.charAt(i);
//          }
//          System.out.println(reverse);
//     }
// }

// 4  check if -n-o- -is prime-

// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int count = 0;
//         for(int i=1;i<=n;i++){
//             if(n % i == 0){
//                 count++;
//             }
//         }
//     if(n == 1){
//         System.out.println("complex");
//     }
//     else if(count == 2){
//         System.out.println("Prime");
//     }
//     else{
//         System.out.println("not prime");
//     }
    
// }
// }

//  5 import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int a = 0;
//         int b = 1;
//         for(int i=0;i<=n;i++){
//             System.out.print(a+" ");
//             int next = a+b;
//             a = b;
//             b = next;
//         }
//     }
// }

//  6 java.util.*;
// class L3{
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

// class L3{
//     public static void main(String args[]){
//         String str = "helo";
//         String reverse = "";
//         for(int i=str.length()-1;i>=0;i--){
//             reverse += str.charAt(i);
//         }
//         if(str.equals(reverse)){
//             System.out.println("palindrome"); 
//         } 
//         else{
//             System.out.println("not palindrome");
//         }
//     }
// }

// // 9 
// class L3{
//     public static void main(String args[]){
//         int n = 6112;
        // int sum = 0;
//         while(n > 0){
//             int ld = n % 10;
//             sum = sum + ld;
//             n = n / 10;
//         }
//         System.out.println(sum);
    // or
//         for(int i=1;i<=5;i++){
//             sum += i;
//         }
//         System.out.println(sum);
        
//     }
// }

// class L3{
//     public static void main(String args[]){
//         int n = 6;
//         int fact = 1;
//         for(int i=2;i<=n;i++){
//             fact *= i;
//         }
//         System.out.println(fact);
//     }
// }

// bubble sort
// class L3{
//     public static void main(String args[]){
//          int arr[] = {7,8,3,1,2};
//          for(int i=0 ; i<arr.length-1;i++){
//             for(int j = 0 ; j < arr.length - i - 1;j++){
//                 if(arr[j]> arr[j + 1]){
//                     int temp = arr[j];
//                     arr[j]= arr[j+1];
//                     arr[j+1]= temp;
//                 }
//             }
//          }
//          for(int  j=0;j<arr. length;j++){
//             System.out.println(arr[j]);
//          }
//         }
// }

//

// 11 
// class L3{
//     public static void main(String args[]){
//         int a[] = {10,20,30};
//         int b[] = {40,50,60,70};
//         int alength = a.length;
//         int blength = b.length;
//         int clength = alength + blength;
//         int c[] = new int[clength];
//         for(int i=0;i<alength;i++){
//             c[i] = a[i];
//         }
//         for(int i=0;i<blength;i++){
//             c[alength + i] = b[i];
//         }
//         for(int i=0;i<clength;i++){
//             System.out.println(c[i]);
//         }

//     }
// }

// find miising number

// class L3{
//     public static int MissingNums(int num[]){
//         int sum = 0;
//         for(int i=0;i<num.length;i++){
//             sum += num[i];
//         }
//         int actualSum = (num.length * (num.length+1)) /2;
//         int  MissingNum = actualSum - sum ;
//         return MissingNum;
//     }
//     public static void main(String args[]){
//         int num[] = {};
//         System.out.println(MissingNums(num));

//     }
// }


// import java.util.*;
// class L3{
//     public static boolean isAnargam(String s , String t){
//         int m = s.length();
//         int n = t.length();
//         if(m!=n){
//             retutn false;
//         } else{
//             int count[] = new int[26];
//             for(int i=0;i<m;i++){
//                 count[s.charAt(i)-'a']++;
//             }
//             for(int i=0;i<n;i++){
//                 count[t.charAt(i) - 'a']--;
//             }
//             for(int i=0;i<count.length;i++){
//                 if(count[i] != 0){
//                     return false;
//                 }
//             }
//             return true;
//         }
//     }
//     public static void main(String args[]){
//         String s = "anargan";
//         String t = "nagaran";
//         System.out.println(isAnargam(s,t));
//     }
// }


// remove duplicate elemnt from array

// sorted
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         int arr[] = {1,2,3,4,4,7,7,7,8,8,9,9};
//         HashSet<Integer> set = new HashSet<>();
//         for(int num:arr){
//             set.add(num);
//         }
//         for(int num : set){
//             System.out.println(num+" ");
//         }
//     }
// }



// find largest subarray (KADANE:S ALGORITHM)
// class L3{
//     public static void main(String args[]){
//         int nums[] = {-2,1,-3,4,-1,2,1,-5,4};
//         System.out.println(maxsum(nums));
//     }
//     public static int maxsum(int nums[]){
//         int sum =0;
//         int max_sum = nums[0];
//         for(int i=0;i<nums.length;i++){
//             sum = sum + nums[i];
//             if(sum > max_sum){
//                 max_sum = sum;
//             } 
//             if(sum < 0){
//                 sum = 0;
//             }
//         }
//         return  max_sum;
//     }
// }

// 23 => count vowel and consonant
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int v=0,c=0;
//         String str = sc.nextLine();
//         str = str.toLowerCase();
//         for(int i=0;i<str.length() ;i++){
//             char ch = str.charAt(i);
//             if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
//                 v++;
//             } else{
//                 c++;
//             }
//         }
//         System.out.println(v + " " + c);
//     }
// }

// CHECK IF NUM IS PERFECT SQUARE
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         int num = 25;
//         int root = (int) Math.sqrt(num);
//         if(root * root == num){
//             System.out.println("perfect square");
//         } else{
//             System.out.println("not perfect");
//         }
//     }
// }

// FIND TH GCD OF TWO NUMBER
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         while(b != 0){
//             int temp = b;
//             b = a % b;
//             a = temp;
//         }
//         System.out.println(a);
//     }
// }

// check num is armstrong
// class L3{
//     public static void main(String args[]){
//         int n = 153;
//         int sum = 0;
//         int copy = n;
//         while(n > 0){
//             int ld = n % 10;
//             sum += Math.pow(ld,3);
//             n /= 10;
//         }
//         n = copy;
//         System.out.println(n == sum);
//     }
// }


// CHECK ANARGAM
// import java.util.Arrays;
// class L3{
//     public static void main(String args[]){
//         String a = "listen";
//         String b = "hi";
//         char s[] = a.toCharArray();
//         char t[] = b.toCharArray();
//         Arrays.sort(s);
//         Arrays.sort(t);
//         if(Arrays.equals(s,t)){
//             System.out.println("ANARGAM");
//         } else{
//             System.out.println("NOT ANARGAM");
//         }
//     }
// // }

// check frequency
// import java.util.*;
// class L3{

//     public static void main(String args[]){
//         int arr[] = {15,16,27,16,15};
//         int n = arr.length;
//         countFreq(arr,n);
//     }
//     static void countFreq(int arr[],int n){
//         HashMap<Integer , Integer> result = new HashMap<>();
//         for(int i=0 ; i<n;i++){
//             if(result.containsKey(arr[i])){
//                 result.put(arr[i],result.get(arr[i])+1);
//             } else{
//                 result.put(arr[i] , 1);
//             }
//         }
//         for(Map.Entry<Integer, Integer> i: result.entrySet()){
//             System.out.println(i.getKey()+" " + i.getValue());
//         }
//     }
// }

// ROTAE AN ARRAY TO THE right BY K STEPS
// import java.util.*;
// class L3{
//     public static void rotate(int nums[],int k){
//         int n = nums.length;
//         k = k % n;
//         reverse(nums,0,n-1);
//         reverse(nums,0,k-1);
//         reverse(nums,k,n-1);
//     }
//     public static void reverse(int[] nums,int start,int end){
//         while(start<end){
//             int temp = nums[start];
//             nums[start] = nums[end];
//             nums[end] = temp;
//             start++;
//             end--;
//         }
//     }
//     public static void main(String args[]){
//         int[] arr = {1,2,3,4,5,6,7};
//         int k = 3;
//         rotate(arr,k);
//         System.out.println(Arrays.toString(arr));
//     }
    
// }

// // move all 0 to end
// class L3{
//     public static void main(String args[]){
//         int arr[] = {1,6,0,3,8,9,0,2};
//         int n = arr.length;
//         int count = 0;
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


// intersection
// import java.util.*;  
// public class L3{
//         public static int intersection(int arr1[],int arr2[]){
//                 HashSet<Integer> set = new HashSet<>();
//                 int count = 0;
//                 for(int i=0;i<arr1.length;i++){
//                         set.add(arr1[i]);
//                 }
//                 for(int j=0;j<arr2.length;j++){
//                         if(set.contains(arr2[j])){
//                                 count++;
//                                 set.remove(arr2[j]);
//                         }
//                 }
//                 return count;
//         }
//         public static void main(String args[]){
//                 int arr1[] = {7,3,9};
//                 int arr2[] = {6,3,9,2,9,4};
//                 System.out.println(intersection(arr1, arr2));

//         }
// }

// conveet binaryn num to decimal
// class L3{
//     public static void main(String args[]){
//         int n  = 1111;
//         int d = 0;
//         int t = n;
//         int i = 0;
//         while(t > 0){
//             int r = t%10;
//             t = t / 10;
//             d = d + r * (int) Math.pow(2,i++);
//         }
//         System.out.println(d);
//     }
// }

// find first non repeating cgaracter
// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         String str = "aagcdefccfbdgbe";
//         HashMap<Character, Integer> map = new HashMap<>();
//         int len = str.length();
//         for(int i=0;i<len;i++){
//             char currrent = str.charAt(i);
//             if(map.containsKey(currrent) == false){
//                 map.put(currrent,1);
//             } else{
//                 int currentFreq = map.get(currrent);
//                 currentFreq++;
//                 map.put(currrent,currentFreq);
//             }
//         }
//         for(int i=0;i<len;i++){
//             char current = str.charAt(i);
//             if(map.get(current) == 1){
//                 System.out.println(current);
//                 return;
//             }
//         }
//         System.out.println("NO");
//     }
// }



// duplicate found
// import java.util.Scanner;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         boolean found = false;
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }

//         for(int i=0;i<n;i++){
//            for(int j =i+1; j<arr.length;j++){
//             if(arr[i] == arr[j]){
//                 System.out.println("duplicate element:");
//                 System.out.print(arr[i]+" ");
//                 found = true;
//                 break;
//             }
//            }

//             }
//             if(!found){
//                 System.out.println("not duplicate found");
//             }
//         }
//     }


// array is sorted 
// class L3{
//     public static void main(String args[]){
//         int arr[] = {1,2,3,7,5};
//         boolean sorted = true;
//         for(int i=0;i<arr.length-1;i++){
//             if(arr[i] > arr[i+1]){
//                 sorted = false;
//                 break;
//             }
//         }
//         if(sorted){
//             System.out.println("ARRAY IS SORTED");
//         } else{
//             System.out.println("ARRAY IS NOT SORETD");
//         }
//     }
// }



// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         ArrayList<Integer> list = new ArrayList<Integer>(Arrays.stream(arr).boxed().toList());
//         Collections.sort(list);
//         System.out.println(list);
//     }
// }

// import java.util.*;
// class L3{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int first = Integer.MIN_VALUE;
//         int second = Integer.MIN_VALUE;
//         for(int i=0;i<n;i++){
//             if(arr[i] > first){
//                 second = first;
//                 first = arr[i];
//             } else if(arr[i] != first && arr[i] > second){
//                 second = arr[i];
//             }
//         }
//         System.out.println(second);
//     }
// }

