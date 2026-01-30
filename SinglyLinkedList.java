import java.util.Scanner;

class node{
        int data ;
        node next;
        node(int data){
            this.data = data;
            this.next = null;
        }
    }

public class SinglyLinkedList{
    static node head = null;
    static node tail = null;
    static void insert(int data){
        node newnode = new node(data);
        if (head==null){
            head = newnode;
            tail = newnode;
        }
        else{
            tail.next = newnode;
            tail = newnode;
        }
    }
    static void display(){
        int count =  0;
        node temp = head;
        while (temp !=null){
            System.out.print(temp.data);
            count++;
            temp = temp.next;
            System.out.println(" -> ");
        }
        System.out.println();
            System.out.println("The Number of nodes : "+count);
    }
   
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
            int num = scan.nextInt();
            while (num >0){
                insert(num);
                num = scan.nextInt();
            }
        display();
    }
}