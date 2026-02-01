// // class Exeption{
// //     public static void main(String args[]){
// //         int[] numerators = {10,100,30,40};
// //         int[] denominators = {1,2,0,4};
// //         for(int i=0;i<numerators.length;i++){
// //             System.out.println(divide(numerators[i],denominators[i]));
// //         }
// //         System.out.println("GOOD JOB ");
// //     }

// //         public static int divide(int a , int b){
// //             try{
// //                 return a/b;
// //             } catch(ArithmeticException e){
// //                 return -1;
// //             }
        
// //     }
// // } 

// import java.util.Scanner;
// class Exeption{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int row = sc.nextInt();
//         int column = sc.nextInt();
//         int arr[][] = new int[row][column];
//         for(int i=0;i<row;i++){
//             for(int j=0;j<column;j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         int scaler = sc.nextInt();
//         for(int i=0;i<row;i++){
//             for(int j=0;j<column;j++){
//                 System.out.println(arr[i][j] * scaler);
//             }
//         }
//     }
// }