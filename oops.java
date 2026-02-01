// oops => object oriented programming language
// class pen{
//     String colour;
//     String brand;
//     public void write(){
//         System.out.println("write something");
//     }
//     public void printcolour(){
//         System.out.println(this.colour);
//     }
//     }
// public class oops{
//     public static void main(String args[]){
//         pen pen1 = new pen();
//         pen1.colour = "blue";
//         pen1.brand = "gel";
//         pen1.write();
//         pen1.printcolour();
//     }
// }

// class Student{
//     int marks;
//     int age;
//     String name;
//     Student(){
//         System.out.println("non paramitize"); // koi parameter nhi dene pdte
//     }

//     public void printinfo(){
//         System.out.println(this.marks);
//         System.out.println(this.age);
//         System.out.println(this.name);
    
//     }
// }
// public class oops{
//     public static void main(String args[]){
//         Student Student1 = new Student();
//         Student1.name = "aman";
//         Student1.age = 24;
//         Student1.marks = 7;
//         Student1.printinfo();

//     }
// }


// class Student{
//     int age;
//     String name;
//     Student(int age,String name){  // paramitize
//         this.age = age;
//         this.name = name;
//     }

//     public void printinfo(){
//         System.out.println(this.age);
//         System.out.println(this.name);
    
//     }
// }

// public class oops{
//     public static void main(String args[]){
//         Student Student1 = new Student(24,"raghav");
//         Student1.printinfo();
//     }
// }


// class Student{
//     int marks;
//     int age;
//     String name;
//     Student(Student S2){
//         this.age = S2.age;
//         this.name = S2.name;
//     }

//     public void printinfo(){
//         System.out.println(this.marks);
//         System.out.println(this.age);
//         System.out.println(this.name);
    
//     }
//     Student(){

//     }
// }
// public class oops{
//     public static void main(String args[]){
//         Student S1 = new Student();
//         S1.name = "amam";
//         S1.age = 24;
//         Student S2 = new Student(S1);
//         S2.printinfo();
//     }
// }


// POLYMORPHISM => jab 1 hi kam ko alag alag tarike s krte h
//1. FUNCTION OVERLOADING => compile time
// 2. FUNCTION OVERridding = runtime

// class Student{
//     String name;
//     int age;
//     public void printinfo(String name){
//         System.out.println(name);
//     }
//     public void printinfo(int age){
//         System.out.println(age);
//     }
//     public void printinfo(String name ,int age){
//         System.out.println(name+age);
//     }
//     Student(){

//     }
// }
// public class oops{
//     public static void main(String args[]){
//         Student S1 = new Student();
//         S1.name = "aman";
//         S1.age = 24;
//         S1.printinfo(S1.name);
//     }

// }


// INHERITANCE => ek class ki property or method jab dusri class le leti h , reusability bdti h
// class Shape{  // base class / parent class
//     String colour;
    
// }
// class triangle extends Shape {   // extend = take it from shape class // child class / subclass

// }
// public class oops{
//     triangle T1 = new triangle();
//     T1.colour  = "red";
//     T1.printtriangle(T1.colour);

// }

// there are 4 type 
// 1. SINGLE LEVEL


// class Shape{
//     public void area(){              
//         System.out.println("display area");
//     }
// }
// class Triangle extends Shape{
//     public void area(int l,int h){
//         System.out.println(1/2*l*h);
//     }
// }
// class equilateralTriangle extends Triangle{   // multitable
//     public void area(int l, int h){
//         System.out.println(1/2*l*h);
//     }
// }

// class circle extends shape{
//     public void area(int r){             // hierachial inheritance
//         System.out.println(r*r);
//     }
// }


// public class oops{
//     public static void main(String args[]){

//     }
// }

// abstract class Animal{
//     abstract void walk();

// }
// class Horse extends Animal{
//     public void walk(){
//         System.out.println("walks on 4 leg");
//     }
// }
// class Chicken extends Animal{
//     public void walk(){
//         System.out.println("walk on 2 legs");
//     }
// }
// public class oops{
//     Horse h1 = new Horse();
//     h1.walk();

// }


-
