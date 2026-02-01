// back_tracking => find all possible solution & use the one you want

// class back_tracking{
//     public static void printpermu(String str, String perm,int idx){
//         if(str.length()==0){
//             System.out.println(perm);
//             return;
//         }
//         for(int i=0;i<str.length();i++){
//             char currChar = str.charAt(i);
//             String newString = str.substring(0,i) + str.substring(i+1);
//             printpermu(newString,perm+currChar,idx+1);
//         }
//     }
//     public static void main(String args[]){
//         String str = "ABC";
//         printpermu(str,"",0);

//     }

// }


// // sudoku solver
// class back_tracking{
//     public boolean helper(char[][] board,int row,int col){
//         int nrow = 0;
//         int ncol = 0;
//         if(col != board.length-1){
//             nrow = row;
//             ncol = col+1;
//         } else{

//         }
//     }
// }

