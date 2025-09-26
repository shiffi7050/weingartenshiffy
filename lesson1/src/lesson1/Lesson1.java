/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lesson1;
import java.util.Scanner;

public class Lesson1 {

  
    public static void printList(Node<Integer> lst){
        Node<Integer> curr = lst;
        while(curr!=null){
            System.out.println(curr.getValue());
            curr = curr.getNext();
        }
    }
    
//סריקה 3
    public static int findMax(Node<Integer>head) {
        int max = Integer.MIN_VALUE;
        Node<Integer> current = head;
        while (current != null) {
            if (current.getValue() > max) {
                max = current.getValue();
            }
            current = current.getNext();
        }
        return max;
    }

    public static int findMin(Node<Integer> head) {

        int min = Integer.MAX_VALUE;
                
        Node<Integer> current = head;
        while (current != null) {
            if (current.getValue() < min) {
                min = current.getValue();
            }
            current = current.getNext();
        }
        return min;
    }

    // סריקה8

    public static void mochlat(Node<Integer>head) {
        Node<Integer> current = head;
        while (current != null) {
            if (current.getValue() <0) {
                current.setValue(Math.abs(current.getValue()));
            }
            current = current.getNext();
        }
    }

    
    
    // סריקה12
    
    
     public static boolean srica12(Node<Integer> LST, int x) {
        Node<Integer> cur = LST;
        int count = 0;
        for (int i = 0; i < x; i++) {
            while (cur != null) {
                if (cur.getValue() == i) {
                    if (count == x) {
                        return false;
                    }
                    
                    count++;
                }
                cur = cur.getNext();
                
            }
            cur = LST;
            count = 0;
            
        }
        return true;
    }
  
 

    
    
    
    
    
    
   public static void main(String[] args) {
     Scanner input = new Scanner(System.in); 
     
     
     
     
//שאלה1 בנית רשימה
   
   Node<Integer> n1 = new Node<>(1);
   Node<Integer> n2 = new Node<>(10);
   Node<Integer> n3 = new Node<>(20);
   Node<Integer> n4 = new Node<>(4);
   Node<Integer> n5 = new Node<>(1);

   n1.setNext(n2);
   n2.setNext(n3);
   n3.setNext(n4);
   n4.setNext(n5);
   printList(n1);
   

 
//שאלה2  בנית רשימה

   Node<Integer> head = new Node<>(1);
   Node<Integer> current = head; 
        for (int i = 2; i <= 10; i++) {
            Node<Integer> newNode = new Node<>(i);
            current.setNext(newNode);
            current = newNode;
        }    
   printList(head);
  
// בנית רשימה שאלה3
    
   int num;
   System.out.println("הכנס מספר");
   num=input.nextInt();
   Node<Integer> head1 = new Node<>(num);
   Node<Integer> current2 = head1; 
        for (int i = 2; i <= 10; i++) {
            System.out.println("הכנס מספר");
            num=input.nextInt();
            Node<Integer> newNode = new Node<>(num);
            current2.setNext(newNode);
            current2 = newNode;
        }    
   printList(head1);
        
   
   
   // מימוש סריקות3
     int max = findMax(n1);
     int min = findMin(n1);

        System.out.println("הערך הגדול ביותר: " + max);
        System.out.println("הערך הקטן ביותר: " + min);
   
   // מימוש סריקה8
   
   
    mochlat(head1);
    System.out.println("-----------");
    printList(head1);
   
    // מימוש סריקה12
    System.out.println(srica12(n1, 3));
   
   }
}

