// variable size(kitne bhi elemnt ho skte h)
// non contagious
// insert in O(1)   Array list ka ulta
// search in O(n)

// add
// class LinkedLists{
//     Node head;
//     class Node {
//         String data;
//         Node next;
//         Node(String data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public void addFirst(String data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = newNode;
//             return;
//         }
//         newNode.next = head;
//         head = newNode;

//     }
//     public void addLast(String data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = newNode;
//         }
//         Node currNode = head;
//         while(currNode.next != null){
//             currNode = currNode.next;
//         }
//         currNode.next = newNode;
//     }
//     public void printList(){
//         if(head == null){
//             System.out.println("list is empty");
//             return;
//         }
//         Node currNode = head;
//         while(currNode != null){
//             System.out.print(currNode.data +" -> ");
//         currNode = currNode.next;


//     }
//     System.out.println("NULL");
//     }
//     public static void main(String args[]){
//         LinkedLists list = new LinkedLists();
//         list.addFirst("a");
//         list.addFirst("is");
//         list.printList();
//         list.addLast("List");
//         list.printList();

//     }
// }


// class LinkedLists{
//     Node head;
//     class Node {
//         String data;
//         Node next;
//         Node(String data){
//             this.data = data;
//             this.next = null;
//         }
//     }
//     public void addFirst(String data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = newNode;
//             return;
//         }
//         newNode.next = head;
//         head = newNode;

//     }
//     public void addLast(String data){
//         Node newNode = new Node(data);
//         if(head == null){
//             head = newNode;
//         }
//         Node currNode = head;
//         while(currNode.next != null){
//             currNode = currNode.next;
//         }
//         currNode.next = newNode;
//     }
//     public void printList(){
//         if(head == null){
//             System.out.println("list is empty");
//             return;
//         }
//         Node currNode = head;
//         while(currNode != null){
//             System.out.print(currNode.data +" -> ");
//         currNode = currNode.next;


//     }
//     System.out.println("NULL");
//     }
//     // delete first
//     public void deleteFirst() {
//         if(head == null){
//             System.out.println("The list is empty");
//             return;
//         }
//         head = head.next;
//     }
//     public void deleteLast(){
//         if(head == null){
//             System.out.println("The list is empty");
//             return;

//     }
//     if(head.next == null){
//         head = null;
//         return;
//     }
//     Node SecondLast = head;
//     Node lastNode = head.next;
//     While(lastNode.next != null){
//         lastNode = lastNode.next;
//         SecondLast = secondLast.next;
//     }
//     SecondLast.next = null;


//     public static void main(String args[]){
//         LinkedLists list = new LinkedLists();
//         list.addFirst("a");
//         list.addFirst("is");
//         list.printList();
//         list.addLast("List");
//         list.printList();
//         list.deletelast();
//         list.printlist();

//     }
// }

// import java.util.*;
// class LinkedLists{
//     public static void main(String args[]){
//         LinkedList<String> list = new LinkedList<String>();
//         list.add("is");
//         list.add("a");
//         list.addFirst("this");
//         list.addLast("list");
//         System.out.println(list);
//         list.add(3,"linked");
//         System.out.println(list);
//         System.out.println(list.get(0));
//         System.out.println(list.size());
//         for(int i=0;i<list.size();i++){
//             System.out.print(list.get(i)+" -> ");
//         }
//         list.remove(1);
//         list.removeFirst();
//         list.removeLast();
//         System.out.println(list);
//     }
// }

// import java.util.*;
// class LinkedLists{
//     public static void main(String args[]){

    
//         LinkedList<Integer> list = new LinkedList<Integer>();
//         list.add(1);
//         list.add(5);
//         list.add(8);
//         list.add(3);
//         list.add(7);
//         list.add(2);
//         for(int i=0;i<list.size();i++){
//             if(list.get(i) == 7){
//                 System.out.println(i);
//             }
//         }
//     }
//     }


//reverse linkedlist       /space complexiyy o(1)  time complexity O(n)



// find the palindrome

// class LinkedList{
//     publc boolean ispalindrome(ListNode head){
//         if(head == null || head.next === null){
//             return true;
//         }
//         ListNode middle = findMiddle(head);
//         ListNode SecondHalfStart = reverse(middle.next);
//         ListNode firsthalfstart = head;
//         while(SecondhalfStart != null){
//             if(firsthalfstart.val != Secondhalfstart.val){
//                 return false;
//             }
//             firsthalfstart = firsthalfstart.next;
//             SecondHalfStart = SecondHalfStart.next;

//         }
//         return true;
//     }
        
//     }

// import java.util.*;
// class LinkedLists{
//     public static void main(String args[]){
//         LinkedList<String> list = new LinkedList<>();
//         list.addFirst("a ->");
//         list.addFirst("is");
//         list.addLast("THIS");
//         System.out.println(list);
//         System.out.println(list.size());
//         for(int i=0;i<list.size();i++){
//             System.out.print(list.get(i)+" ->");
//         }
//         System.out.println("null");
//         list.removeFirst();
//         System.out.println(list);
//         list.removeLast();
//         System.out.println(list);
//         list.remove(3);
//     }
// }

