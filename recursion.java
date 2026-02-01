// RECURSION => a function that call itself



// PRINT NUMBERS FROM 5 TO 1
// public class recursion{
//     public static void printnum(int n){
//         if(n == 0){
//             return;
//         }
//         System.out.println(n);
//         printnum(n-1);
//     }
//     public static void main(String args[]){
//         int n = 5;
//         printnum(n);
//     }
// }

// print number from 1 to 5
// class recursion{
//     public static void printnum(int n){
//         if(n == 6)
//         return;

//         System.out.println(n);
//         printnum(n+1);
//     }
//     public static void main(String args[]){
//         int n =1;
//         printnum(n);
//     }
//     }


// PRINT SUM OF FIRST N NATURAL NUM

// class recursion{
//     public static int sum(int n){
//         if(n == 0){
//             return 0;
//         }
//         return n+sum(n-1);
//     }
//     public static void main(String args[]){
//         System.out.println(sum(5));
//     }
// }

// 2 type

// class recursion{
//     public static void printsum(int i,int n,int sum){
//         if(i > n){
//             System.out.println(sum);
//             return;
//         }
//         sum +=i;
//         printsum(i+1,n,sum);
//     }
//     public static void main(String args[]){
//         printsum(1,5,0);
//     }
// }

// PRINT FACT OF N
// class recursion{
//     public static int pf(int n){
//         if(n == 1){
//             return 1;
//         }
//        int f_1 = pf(n-1);
//        int f_2 = n * f_1;
//        return f_2;


//     }
//     public static void main(String args[]){
//         int n = 5;
//         System.out.println(pf(n));
//     }
// }



// PRINT THE FIBONACCI SERIES

// class recursion{
//     public static void fib(int a,int b,int n){
//         if(n == 0){
//             return;
//         }
//         int c = a+b;
//         System.out.println(c);
//         fib(b,c,n-1);
//     }
//     public static void main(String args[]){
//         int a = 0, b=1;
//         System.out.println(a);
//         System.out.println(b);
//         int n=7;
//         fib(a,b,n-2);
//     }
// }


//  PRINT THE x^n (stack height = n)


// class recursion{
//     public static int calpow(int x, int n){
//         if(n == 0){
//             return 1;
//         }
//         if(x == 0){
//             return 0;
//         }
//         int xpow1 = calpow(x,n-1);
//         int xpow = x * xpow1;
//         return xpow;
//     }
//     public static void main(String args[]){
//         int x = 2;
//         int n = 5;
//         System.out.println(calpow(x,n));
//     }
// }


// stack height x^n (stack height = logn)
// class recursion{
//     public static int calpow(int x, int n){
//         if(n == 0){
//             return 1;
//         }
//         if(x == 0){
//             return 0;
//         }
//         // if n is even
//         if(n % 2 == 0){
//             return calpow(x,n/2) * calpow(x,n/2);
//         }
//         else{ // n is odd
//             return calpow(x,n/2) * calpow(x,n/2) * x;
//         }
//     }
//     public static void main(String args[]){
//         int x=2,n=5;
//         int ans = calpow(x,n);
//         System.out.println(ans);
//     }
// }


// tower of hanoi
// time complexity O(2^n-1) ~~ O(2^n)

// class recursion{
//     public static void tower(int n,String src, String helper, String dest[]){
//         if(n == 1){
//             System.out.println("transfer disk" + n + "from"+src+"to"+dest);
//             return;
//         }
//         tower(n-1,src,dest,helper);
//         System.out.println("transfer disk" + n + "from"+src+"to"+dest);
//         tower(n-1,helper,src,dest);
//     }
//     public static void main(String args[]){
//         int n = 1;
//         tower(n,"s","h","d");
//     }
// }

// print a string in reverse
// class recursion{
//     public static void printrev(String str, int idx){
//         if(idx == 0){
//             System.out.println(str.charAt(idx));
//             return;
//         }
//         System.out.print(str.charAt(idx));
//         printrev(str,idx-1);
//     }
//     public static void main(String args[]){
//         String str = "gla university";
//         printrev(str, str.length()-1);
//     }

//     }

// FIND FIRST AND LAST OCCURENCE OF AN ELEMENT IN STRING
// TIME COMPLEXITY = O(N);  JHA N H STRING KI LENGTH
// class recursion{
//     public static int first = -1;
//     public static int last = -1;
//     public static void findoccurance(String str, int idx, char element){
//         if(idx == str.length()){
//             System.out.println(first);
//             System.err.println(last);
//             return;
//         }
//         char currChar = str.charAt(idx);
//         if(currChar == element){
//             if(first == -1){
//                 first = idx;
//             }else{
//                 last = idx;
//             }
//         }
//         findoccurance(str, idx+1,element);
//     }
//     public static void main(String args[]){
//         String str = "abaacdaefaah";
//         findoccurance(str,0,'a');
        
//     }
// }


// CHECK IF ARRAY IS SORTED 
// public class recursion{
//     public static boolean isSorted(int arr[],int idx){
//         if(idx == arr.length-1){
//             return true;
//         }
//         if(arr[idx] < arr[idx+1]){
//             return isSorted(arr, idx+1);
//         } else{
//             return false;
//         }
//     }
//     public static void main(String args[]){
//         int arr[] = {1, 3, 5};
//         System.out.println(isSorted(arr,0));
//     }
// }


// move all x to the end of string

// class recursion{
//     public static void moveall(Sring str, int idx, int count, String newString){
//         char currchar = str.charAt(idx);
//         if(currchar == 'x'){
//             count++;
//             moveall(str, idx+1, count, newString);
//         }else{
//             newString += currChar;
//              moveall(str, idx+1, count, newString);
//         }
//     }
//     public static void main(String args[]){
//         String str = "axbcxxd";
//         moveall(str,0,0,"");
    // }
// }


// print all permutation of a string (all possible combination of letter)
// class recursion{
//     public static void prem(String str, String perm){
//         for(int i=0;i<str.length;i++){
//             char currChar = str.charAt(i);
//             String newStr = str.substring(0,i) + str.substring(i+1);

//         }
//     }
//     public static void main(String args[]){

//     }
// }