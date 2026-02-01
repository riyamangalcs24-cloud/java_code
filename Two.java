// public class Two{
//     public static void main(String[] args) {
//         int[] arr = {10, 20, 10, 30, 20, 10, 40};
//         boolean[] visited = new boolean[arr.length];

//         System.out.println("Element | Frequency");
//         for (int i = 0; i < arr.length; i++) {
//             if (visited[i]) continue; 

//             int count = 1;
//             for (int j = i + 1; j < arr.length; j++) {
//                 if (arr[i] == arr[j]) {
//                     count++;
//                     visited[j] = true; 
//                 }
//             }
//             System.out.println(arr[i] + " " + count);
//         }
//     }
// }

// write a java program to print unique element in java

// import java.util.Scanner;
// class Two{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             boolean isUnique = true;
//             for(int j=0;j<n;j++){
//                 if(i!=j && arr[i] == arr[j]){
//                     isUnique = false;
//                     break;
//                 }
//             }
//             if(isUnique){
//                 System.out.println(arr[i]);
//             }
//             }
//         }
//     }


// import java.util.Scanner;
// class Two{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char ch = sc.next().charAt(0);
//         String result = ((ch >= 'a' && ch <= 'z' ) || (ch >= 'A' && ch <= 'Z')) ? "alphabet" : "not an";
//         System.out.println(ch + " " +result);
//     }
// }

// import java.util.Scanner;
// class Two{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         char ch = sc.next().charAt(0);
//         if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
//             System.out.println("vowel");
//         } else{
//             System.out.println("CONSONENT");
//         }
//     }
// }


// import java.util.Scanner;
// class Two{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int first=Integer.MIN_VALUE  , second = Integer.MIN_VALUE;
//         int arr[] = {98,48,56,67,65};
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

