// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         StringBuilder sb = new StringBuilder(str);
//         sb.reverse();
//         if(str.equals(sb.toString())){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int reverse = 0;
//         int copy = n;
//         while(n > 0){
//             int ld = n % 10;
//             reverse = reverse * 10 + ld;
//             n /= 10;
//         }
//         if(reverse == copy){
//             System.out.println("PALINDROME");
//         } else{
//             System.out.println("NOT PALINDROME");
//         }
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n =  sc.nextInt();
//         boolean flag = true;
//         for(int i=2;i<n;i++){
//             if(n % i == 0){
//                 flag = false;
//                 break;
//             }
//         }
//         if(flag == true){
//             System.out.println("PRIME");
//         } else{
//             System.out.println("NOT PRIME");
//         }
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         int count = 0 ;
//         for(int i=0;i<str.length();i++){
//             Character ch = str.charAt(i);
//             if(ch == 'a' || ch == 'e' || ch == 'i' ||ch == 'o' ||ch == 'u'){
//                 count++;
//             } else{
//                 continue;
//             }
//         }
//         System.out.println(count);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         int max = Integer.MIN_VALUE;
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             if(max < arr[i]){
//                 max = arr[i];
//             }
//         }
//         System.out.println(max);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         HashSet<Integer> set = new HashSet<>();
//         for(int i=0;i<=n;i++){
//             int x = sc.nextInt();
//             set.add(x);
//         }
//         System.out.println(set);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         Arrays.sort(arr);
//         for(int i=0;i<n;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int m = sc.nextInt();
//         int temp = m;
//         m = n;
//         n = temp;
//         System.out.println(n);
//         System.out.println(m);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         int even = 0;
//         int odd = 0;
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int max = Integer.MIN_VALUE;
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
// class Link{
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
//             if(first < arr[i]){
//                 second = first;
//                 first = arr[i];
//             } else if(arr[i] > second){
//                 second = arr[i];
//             }
//         }
//         System.out.println(second);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         Arrays.sort(arr);
//         for(int i : arr){
//             System.out.println(arr[i]);
//         }
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum = 1;
//         while(n > 0){
//             int ld = n % 10;
//             sum *= ld;
//             n /= 10;
//         }
//         System.out.println(sum);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a[] = {2,3,5};
//         int b[] = {5,4,7};
//         int alength = a.length;
//         int blength = b.length;
//         int clength = alength + blength;
//         int c[] = new int[clength];
//         for(int i=0;i<alength;i++){
//             c[i] = a[i];
//         }
//         for(int i=0;i<blength;i++){
//             c[alength+i] = b[i];
//         }
//         Arrays.sort(c);
//         for(int i=0;i<clength;i++){
//             System.out.println(c[i]);
//         }
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int arr[] = {1,2,3,5};
//         int n = sc.nextInt();

//         int sum = 0;
//         for(int i=0;i<arr.length;i++){
//             sum += arr[i];
//         }
//         int actualSum = ((n)*(n+1))/2;
//         int MissingNum = actualSum - sum;
//         System.out.println(MissingNum);
//     }
// }

// import java.util.*;
// class Link{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int digit = String.valueOf(n).length();
//         int num = n;
//         int sum = 0;
//         while(n > 0){
//             int ld = n % 10;
//             sum += Math.pow(ld,digit);
//             n /= 10;
//         }
//         n = num;
//         if(n == sum){
//             System.out.println("ARMSTRONG");
//         } else{
//             System.out.println("NOT ARMSTRONG");
//         }
//     }
// }


