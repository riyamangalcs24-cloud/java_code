// import java.util.Scanner;
// class Mid2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int last = n%10;
//         int first = n;
//         while(first > 10){
//             first = first / 10;
//         }
//         System.out.println(first);
//         System.out.println(last);
//         int sum = first+last;
//         System.out.println(sum);
//     }
// }

// import java.util.Scanner;
// class Mid2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int freq[] = new int[10];
//         int temp = Math.abs(a);
//         while(temp > 0){
//             int digit = temp % 10;
//             freq[digit]++;
//             temp = temp / 10;
//         }
//         for(int i=0;i<10;i++){
//             if(freq[i] != 0){
//                 System.out.println(freq[i]);
//             }
//         }
//     }
// }

// import java.util.Scanner;
// class Mid2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n =sc.nextInt();
//         boolean flag=true;
//         if(n <=1){
//             flag = false;
//         } else{
//             for(int i=2;i<Math.sqrt(n);i++){
//                 if(n % i == 0){
//                     flag = false;
//                 }
//             }
//             if(flag){
//                 System.out.println("PRIME");
//             } else{
//                 System.out.println("NOT PRIME");
//             }
//         } 
//     }
// }

// import java.util.Scanner;
// class Mid2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int digit = String.valueOf(n).length();
//         int copy = n;
//         int sum = 0;
//         while(n > 0){
//             int ld = n % 10;
//             sum +=Math.pow(ld,digit);
//             n = n / 10;
//         }
//         if(copy == sum){
//             System.out.println("ARMSTRONG");         
//         } else{
//             System.out.println("NOT ARMSTRONG");
//         }
//     }
// }

// import java.util.Scanner;
// class Mid2{
//     String name;
//     int age;
//     Mid2(String name, int age){
//         this.name=name;
//         this.age=age;
//     }
//     void show(){
//         System.out.println("name =>"+name+" age=>"+age);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String name = sc.nextLine();
//         int age = sc.nextInt();
//         Mid2 a = new Mid2(name,age);
//         a.show();
//     }
// }

// class Mid2{
//     private String name;
//     private int age;
//     public String getname(){
//         return name;
//     }
//     public void setname(String name){
//         this.name = name;
//     }
//     public int getage(){
//         return age;
//     }
//     public void setage(int age){
//         this.age=age;
//     }

//     public static void main(String args[]){
//         Mid2 s = new Mid2();
//         s.setname("RIYA");
//         s.setage(16);
//         System.out.println(s.getname());
//         System.out.println(s.getage());
//     }
// }


// class Animal{
//     void eat(){
//         System.out.println("EAT!");
//     }
//     class Dog extends Animal{
//         void bark(){
//             System.out.println("BARK!");
//         }
//     }
//     public static void main(String args[]){
//         Animal a = new Animal();
//         a.eat();
//     }
// }


// import java.util.Scanner;
// class Mid2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n =sc.nextInt();
//         boolean flag=true;
//         if(n <=1){
//             flag = false;
//         } else{
//             for(int i=2;i<Math.sqrt(n);i++){
//                 if(n % i == 0){
//                     flag = false;
//                 }
//             }
//             if(flag){
//                 System.out.println("PRIME");
//             } else{
//                 System.out.println("NOT PRIME");
//             }
//         } 
//     }
// }

public interface Animal{
    void eat();
    void sleep();

}
class Dog implements Animal{
    public void eat(){
        System.out.println("DOG EATS MEAT");
    }
    public void sleep(){
        System.out.println("DOG SLEEP");
    }
}
public class main{
    public static void main(String args[]){
        Dog d = new Dog();
        d.eat();
        d.sleep();
    }
}