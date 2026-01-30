
class Node {
    int data;
    Node next ;

    Node (int data)
    {
        this.data = data;
        this.next = null;
    }

    public static void main(String[] args) {
        Node one = new Node(10);
        Node two = new Node(20);
        Node three = new Node(30);

        one.next = two;
        two.next = three;

        Node temp = one;

        while(temp!=null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
}