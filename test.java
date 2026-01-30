
import java.util.Scanner;


class Node {

    int data;
    Node next;

    Node (int data)
    {
        this.data = data;
        this.next = null ;

    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        
        System.out.println("Enter the number of  nodes : "  );
        int n = sc.nextInt();
        
        Node head = null;
        Node tail = null;

        for (int i = 0; i <n ;i++)
        {
            System.out.println("Enter the node  data" + (i) );
            int data = sc.nextInt();

            Node newNode = new Node(data);

            

            if(head ==null)
            {
               head = newNode;
               tail = newNode;
            }
            else {
                tail.next = newNode;
                tail = newNode;

            }

            display(head);
        }
    }

    static void display(Node head)
        {
 
            Node temp = head;
            while(temp!=null)
            {
                System.out.println(temp.data);
                temp = temp.next;               
            }
        }
}