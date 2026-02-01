// strings are non primitive
// STRINGS ARE IMMUTABLE
// immutable => means changes nhi kr skte

// import java.util.*;
// import java.util.*;
// public class Strings{
//     public static void main(String args[]){
//         // string declaration
//         // String name = "tony";
//         // String full name = "tony johny";
//         // String sentence = "my name is tony";
//         // String name = "hello i am riya";
//         // System.out.println(name);
//         // Scanner sc = new Scanner(System.in);
//         // String name = sc.nextLine();
//         // System.out.println("your name is :" + name);
//     }
// }


// import java.util.*;
// public class Strings{
//     public static void main(String args[]){

//         // CONCATENATION 
//         String first_name = "tony";
//         String lastname = "stark";
//         String full_name = first_name + " " + lastname;
//         System.out.println(full_name);
//     }

// }

// LENGTH


// import java.util.*;
// public class Strings{
//     public static void main(String args[]){
//         String full_name = "tony stark";
//         System.out.println(full_name.length());


//         // CHARACT
//         for(int i=0;i<full_name.length();i++){
//             System.out.println(full_name.charAt(i));
//         }
//     }
// }


// compare two strings
// why use compareto if == is before that =>bcoz == fail in many cases
// public class strings{
//     public static void main(String args[]){
//         String a = "hello";
//         String b = "hi";
//         if(a.compareTo(b)){
//             System.out.println("s");
//         }
//         else{
//             System.out.println("ne");
//         }

//     }
// }

//   SUBSTRINGS

// public class strings{
//     public static void main(String args[]){
//         String name = "riya mangal";
//         String n = name.substring(2,6);
//         System.out.println(n);
//     }
// }





///   --------------------------------- STRING BUILDER --------------------------------------------
// more time ki vjah s string builder ka use kiya jata h
//memory are two type =>  stack or heap memory 
// normal variable stack  m create hote h
// or values  heap m create hoti h


// public class string{
//     public static void main(String args[]){
//          StringBuilder sb = new StringBuilder("t");
//          System.out.println(sb);

//          // char at idx 0
//          System.out.println(sb.charAt(0));

//          // set char at idx 0
//          sb.setCharAt(0,'p');
//          System.out.println(sb);

        // insert char at idx
        // sb.insert(2,'n');
        // System.out.println(sb);

        // delete function
        // sb.delete(2,3);
        // System.out.println(sb);


        // apppend function
        // sb.append("e");
        // sb.append("o");
        // System.out.println(sb);


    ///length
//     System.out.println(sb.length());


//     }
// }



// REVERSE A STRING

// public class strings{
//     public static void main(String args[]){
//         StringBuilder sb = new StringBuilder("hello");
//         for(int i=0;i<sb.length()/2;i++){
//             int front = i;
//             int back = sb.length()-1-i;
//             char frontChar = sb.charAt(front);
//             char backChar = sb.charAt(back);

//             sb.setCharAt(front,backChar);
//             sb.setCharAt(back,frontChar);
//         }
//         System.out.println(sb);
//     }
// }