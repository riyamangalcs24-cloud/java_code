// stack (last in first out) (lefo)=> push ,pop,peek  O(1)

// stack have 3 implementation => ARRAY , ARRAYLIST -, LINKED LIST -
// class StackClass{
//     static class Node{
//         int data;
//         Node next;
//         public Node(int data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     static class Stack{
//         public static Node head;
//         public static boolean isempty(){
//             return head == null;
//         }
//         public static void push(int data){
//             Node newNode = new Node(data);
//             if(isempty()){
//                 head = newNode;
//                 return;
//             }
//             newNode.next = head;
//             head = newNode;
//         }
//         public static int pop(){
//            if(isempty()){
//             return -1;
//            }
        
//         int top = head.data;
//         head = head.next;
//         return top;
//         }
        
//     }
//     public static int peek(){
//         if(isempty()){
//             return -1;
//         }
//         return head.data;
//     }
//     public static void main(String args[]){
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         while(!s.isempty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }


// import java.util.*;
// public class StackClass{
//     class Stack{
//         static ArrayList<Integer> list = new ArrayList<Integer>();
//         public static boolean isEmpty(){ 
//             return list.size() == 0;
//         }
//         public static void push(int data){
//             list.add(data);
//         }
//         public static int pop(){
//             if(isEmpty()){
//                 return -1;
//             }
//             int top = list.get(list.size()-1);
//             list.remove(list.size()-1);
//             return top;
//         }
//         public static int peek(){
//             if(isEmpty()){
//                 return -1;
//             }
//             return list.size()-1;
//         }
//     }
//     public static void main(String args[]){
//         Stack s = new Stack();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         s.push(4);
//         while(!s.isEmpty()){
//             System.out.println(s.peek());
//             s.pop();
//         }

//     }
// }


// java collection framework
// import java.util.*;
// public class StackClass{
//     public static void main(String args[]){
//         Stack<Integer>s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         while(!s.empty()){
//             System.out.println(s.peek());
//             s.pop();
//         }
//     }
// }


// push at bottom of stack
// import java.util.*;
// public class StackClass{
//     public static void pushat(int data,Stack<Integer>s){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         pushat(data,s);
//         s.push(top);
//     }
//     public static void main(String args[]){
//         Stack<Integer>s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         pushat(4,s);
//         while(!s.isEmpty()) {
//             System.out.println(s.peek());
//             s.pop();
//         }


//     }
// }

// import java.util.*;
// public class StackClass{
//     public static void pushat(int data,Stack<Integer>s){
//         if(s.isEmpty()){
//             s.push(data);
//             return;
//         }
//         int top = s.pop();
//         pushat(data,s);
//         s.push(top);
//     }
//     public static void reverse(Stack<Integer>s){
//         if(s.isEmpty()){
//             return;
//         }
//         int top = s.pop();
//         reverse(s);
//         pushat(top,s);
//     }
//     public static void main(String args[]){
//         Stack<Integer>s = new Stack<>();
//         s.push(1);
//         s.push(2);
//         s.push(3);
//         reverse(s);
//         while(!s.isEmpty()) {
//             System.out.println(s.peek());
//             s.pop();
//         }


//     }
// }


class StackClass{
    public static void main(String args[]){
        Stack <Integer
    }
}