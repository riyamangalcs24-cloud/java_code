// public class Main{
//     public static void main(String args[]){
//         Circle a  = new Circle(6);
//         Rectangle r = new Rectangle(4,5);
//         a.area();
//         a.perimeter();
//         r.area();
//         r.perimeter();
//     }
// }

import java.util.Scanner;
class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        StringBuilder sb = new StringBuilder();
        sb.reverse();
        if(sb.equalsTo(str)){
            System.out.println("PALINDROME");
        } else{
            System.out.println("NOT PALINDROME");
        }
    }
}