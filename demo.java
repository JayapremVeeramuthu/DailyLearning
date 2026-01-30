
class Node {
    int data ;
    Node next;

    Node(int data)
    {
        this.data = data;
        this.next = null;
        
    }

    public static void main(String[] args) {
        
        Node newNode = new Node(10);
        Node newNode1 = new Node(20);
        Node newNode2 = new Node(30); 

        newNode.next = newNode1;
        newNode1.next = newNode2;

        Node temp = newNode;

        while(temp!=null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }


    }
}