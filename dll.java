
class Node{

 int data;
 Node next;
 Node prev;

 Node (int data)
 {
    this.data = data;
    this.next=null ;
    this.prev = null;

 }
 public static void main(String[] args) {
     
    Node head = new Node(10);
    Node nextnode = new Node(20);
    Node nexttnode = new Node(30);

    head.next = nextnode;
    nextnode.prev = head;

    nextnode.next = nexttnode;
    nexttnode.prev= nextnode;

    PrintForward(nexttnode);

 }

 static void PrintForward(Node tail)
 {
    Node temp = tail;
    while(temp!=null)
    {
        System.out.println(temp.data);
        temp = temp.prev;
    }re
 }
}