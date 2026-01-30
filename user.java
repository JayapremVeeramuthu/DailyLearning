import java.util.*;

class Node {
    int data;
    Node next;

    Node (int data)
    {
        this.data = data;
        this.next =null;
    }

    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the number of nodes : ");

        Node head = null;
        Node tail = null;

        int n = sc.nextInt();

        for (int i = 1 ; i<n; i++)
        {
            System.out.println("Enter the Node data's :" + (i));
            int data = sc.nextInt();

            Node newNode = new Node(data);

              if(head==null)
        {
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            tail = newNode;   
            
        }
        }    

        display(head);
    }
     static void display(Node head)
    {
        Node temp = head ;

        while(temp!=null)
        {
           System.out.print(temp.data + " " );
           temp = temp.next;
        }
        System.out.print("Null");
    }
}

