// queue is fifo

// queue using array for circular queue
// (REAR + 1) % SIZE  == FRONT
// public class Queue{
//     static int arr[];
//     static int size;
//     static int rear = -1;
//     Queue(int n){
//         arr = new int[n];
//         this.size = n;
//     }
//     public static boolean isempty(){
//         return rear = -1 && front == -1;
//     }
//     public static boolean isfull(){
//         return (rear+1) % size == front;
//     }

//     // add
//     public static void add(int data){
//         if(isfull()){
//             System.out.println("full queue");
//             return;
//         }
//         rear = (rear + 1) % size;
//         arr[rear] = data;
//     }

//     //  dequeue
//     public static int remove(){
//         if(isempty()){
//             System.out.println("empty");
//             return -1;
//         }
//         int front = arr[0];
//         for(int i=0;i<rear;i++){
//             arr[i] = arr[i+1];
//         }
//         rear--;
//         return front;
//     }
//     public static int peek(){
//         if(isempty()){
//             System.out.println("empty");
//             return -1;
//         }
//         return arr[0];
//     }
//     public static void main(String args[]){
//         Queue q = new Queue(5);
//         q.add(1);
//         q.add(2);
//         q.add(3);
//         while(!q.isempty()){
//             System.out.println(q.peek());
//             q.remove();
//         }
//     }
// }



// import java.util.*;
// class Queuep{
//     public static void main(String args[]){
//         // Queue<Integer> q = new ArrayDeque<>();
//         Queue<Integer> q = new LinkedList<>();

//         q.add(1);
//         q.add(2);
//         q.add(3);
//         while(!q.isEmpty()){
//             System.out.println(q.peiek);
                // q.pop();
// } 


