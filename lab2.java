// class lab2{
//     String title;
//     String author;
//     double price;
//     lab2(String title, String author, double price){
//         this.title = title;
//         this.author = author;
//         this.price = price;
//     }
//     void displayDetails(){
//         if(price<0|| author.equals(null)){
//             return -1;
//         }
//         else{
//         System.out.println("TITLE: "+title);
//         System.out.println("AUTHOR "+author);
//         System.out.println("price "+price);
//         }
//     }
//     public static void main(String args[]){
//         lab2 a = new lab2("java basics","john doe",450.50);
//         a.displayDetails();
//     }
// }


// class lab2{
//     String brand;
//     String model;
//     public lab2(){
//         this.brand = 4.5;
//         this.model  = 4.4;
//     }
//     public lab2(String brand, String model){
//         this.brand = brand;
//         this.model = model;
//     }
//     public void display(){
//         System.out.println("bramd "+brand);
//         System.out.println("model "+model);
//     }
//     public static void main(String args[]){
//        lab2 a = new lab2("hi","hello");
//         a.display();
//         lab2 b = new lab2();
//         b.display();
//     }
// }


// class lab2{
//     public int add(int a , int b){
//         if(a < 0 || b < 0){
//             return -1;
//         }
//         return a+b;
//     }
//     public int add(int a , int b, int c){
//         if(a<0||b<0||c<0){
//             return -1;
//         }
//         return a+b+c;
//     }
//     public double add(double a, double b){
//         return a+b;
//     }
//     public static void main(String args[]){
//         lab2 m = new lab2();
//         System.out.println("add(5,10) => "+m.add(5,10));
//         System.out.println("add(5,10,15) => "+m.add(5,10,15));
//         System.out.println("add(5.5,4.5) => "+m.add(5.5,4.5));
//     }
// }


// class lab2{
//     private String name;
//     private int age;
//     public String getname(){
//         return name;
//     }
//     public void setname(String name){
//         this.name = name;
//     }
//     public int getage(){3e
//         return age;
//     } 
//     public void setage(int age){
//         this.age = age;
//     }
//     public static void main(String args[]){
//         lab2 s = new lab2();
//         s.setname("riya");
//         s.setage(19);
//         System.out.println(s.getname());
//         System.out.println(s.getage());

//     }
// }


// class lab2{
//     int id;
//     String name;
//     double salary;
//     public lab2(int id,String name, double salary ){
//         this.id = id;
//         this.name = name;
//         this.salary = salary;
//     }
//     public int getid(){
//         if(id > 0) return -1;
//         return id;
//     }
//     public String getname(){
//         return name;
//     }
//     public double getsalary(){
//         if(salary < 0) return -1;
//         return salary;
//     }
//     public void displayDetails(){
//         System.out.println("id : "+id);
//         System.out.println("name :" + name);
//         System.out.println("salary : "+salary);
//     }
//     public static void main(String args[]){
//         lab2 a = new lab2(101,"ravi kumar",50000);
//         a.displayDetails();
//     }
// }


// class lab2{
//     String title;
//     String author;
//     double price;
//     lab2(String title,String author,double price){
//         this.title = title;
//         this.author = author;
//         this.price = price;
//     }
//     public void displayDetails(){
//         System.out.print("title :" + title);
//         System.out.print("author: "+ author);
//         System.out.println("price :"+ price);
//     }
//     public static void main(String args[]){
//         lab2 a = new lab2("java programming ","james gosling ",599.0);
//         a.displayDetails();
//     }
// }

// class lab2{
//     double length;
//     double breadth;
//     lab2(){
//         this.length = "unknown";
//         this.breadth = "unknown";
//     }
//     lab2(double length,double breadth){
//         this.length = length;
//         this.breadth = breadth;
//     }
//     public void calculateArea(){
//         System.out.println("length: "+length);
//         System.out.println("breadth "+breadth);
//     }
//     public static void main(String args[]){
//         lab2 a = new lab2(5,6);
//         a.calculateArea();
//     }
// }

// class lab2{
//     String name;
//     double marks;
//     public lab2(String name , double marks){
//         this.name = name;
//         this.marks = marks;
//     }
//     void dispalyInfo(){
//         System.out.println("name :"+name);
//         System.out.println("marks :"+marks);
//     }

//     public static void main(String args[]){
//         lab2 a = new lab2("riya",100.9);
//         a.dispalyInfo();
//     }
// }

// class lab2(){
//     String accountno;
//     double balence;
//     public String getaccountno(){
//         return accountno;
//     }
//     public void setBalence(double balence){
//         this.balence = balence;
//     }
//     public double getBalence(){
//         return balence;
//     }
//     public static void main(String args[]){
//         lab2 a = new lab2(){
            
//         }
//     }
// }

// find second largest element
// import java.util.*;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int first = Integer.MIN_VALUE , second = Integer.MIN_VALUE;
//         for(int i=0;i<n;i++){
//             if(arr[i] > first){
//                 second = first;
//                 first = arr[i];
//             } 
//             else if(arr[i] > second && arr[i] != first){
//                 second = arr[i];
//             }
//         }
//         System.out.println(second);

//     }
// }

// import java.util.Scanner;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter 1 size");
//         int n = sc.nextInt();
//         System.out.println("enter 2 size");
//         int m = sc.nextInt();
//         int arr[][] = new int[n][m];
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//                 arr[i][j] = sc.nextInt();
//             }
//         }
//         int max = Integer.MIN_VALUE;
//         int row = -1 , col = -1;
//         for(int i=0;i<n;i++){
//             for(int j=0;j<m;j++){
//               if(arr[i][j] > max){
//                 max = arr[i][j];
//                 row = i;
//                 col = j;
//               }
              
//             }
//             System.out.println("FOUND AT IDX = "+max );
//             System.out.println("FOUND AT IDX = "+row + col);

//             }
//         }

        
//     }

// import java.util.*;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int temp = n;
//         int reverse = 0;
//         while(n > 0){
//             int ld = (n % 10);
//             reverse = reverse * 10 + ld;
//             n = n / 10;
//         }
//         if(temp == reverse){
//             System.out.println("palindrome");
//         } else{
//             System.out.println("not palindrome");
//         }
//     }
// }

// import java.util.Scanner;
// class lab2{
//     static boolean isPrime(int n){
//         for(int i=2;i<n/2;i++){
//             if(n % i == 0){
//                 return false;
//             }
//             return true;
//         }
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         if(isprime(n)){
//             System.out.println("a is prime");
//         } else{
//             System.out.println("NOT PRIME");
//         }
//     }
// }


// import java.util.Scanner;

// class Lab2 {
//     static boolean isPrime(int n) {
//         if (n <= 1) return false;  
//         for (int i = 2; i <= n / 2; i++) {
//             if (n % i == 0) {
//                 return false;  
//             }
//         }
//         return true; 
//     }

//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int n = sc.nextInt();

//         if (isPrime(n)) {
//             System.out.println(n + " is PRIME");
//         } else {
//             System.out.println(n + " is NOT PRIME");
//         }
//     }
// }

// import java.util.*;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String s1 = sc.nextLine();
//         // System.out.println(str.length());
//         String s2 = new String(s1);
//         System.out.println(s1);
//         System.out.println("copied string :"+s2);

//     }
// }



// class lab2{
//     public static void main(String args[]){
//         String s1 = "hello from java";
//         String[] s2 =s1.split(" ");
//         for(int i=s2.length-1;i>=0;i--){
//             System.out.print(s2[i]+" ");
//         }

//     }
// }

// import java.util.Scanner;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String str = "hello1@";
//         int alpha = 0;
//         int spchar = 0;
//         int digit = 0;
//         for(int i=0;i<str.length();i++){
//             char ch = str.charAt(i);
//             if(Character.isLetter(ch)){
//                 alpha++;
//             } else if(Character.isDigit(ch)){
//                 digit++;
//             }
//             else{
//                 spchar++;
//             }
//         }
//         System.out.println(alpha);
//         System.out.println(digit);
//         System.out.println(spchar);
//     }
// }

// import java.util.Scanner;
// class lab2{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         String a = sc.nextLine();
//         int v = 0, c = 0;
//         for(int i=0;i<a.length();i++){
//             char ch = a.charAt(i);
//             if(ch >= 'a' && ch <= 'z'){
//                 if(ch == 'a' || ch == 'e'||ch=='i'||ch=='o'||ch=='u'){
//                     v++;
//                 } else{
//                     c++;
//                 }

//             } else{
//                 System.out.println("INVALId");
//             }
//         }
//             System.out.println(v);
//             System.out.println(c);
        
//     }
// }


// 9.	Write a Java program to insert an element in an array.