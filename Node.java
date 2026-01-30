
class Node {

    int data;
    Node next;

    Node (int data)
    {
        this.data = data;
        this.next = null;

    }

    public static void main(String[] args) {
        
        Node head = new Node (10);
        Node head1 = new Node (20);
        Node head2 = new Node (30);
    
        head.next = head1;
        head1.next = head2;

        Node temp = head;
        while (temp!=null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

}