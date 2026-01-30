
public class DoublyLinkedList {

    static class Node {
        String url;
        Node prev , next; 

        Node (String url)
        {
            this.url = url;
        }
    }
    Node current ;
    
    void visit (String url){
        Node newNode = new Node(url);

        if(current!=null)
        {   
            current.next = newNode ;
            newNode.prev =current;

        }
        current = newNode ;


    }
    void back() {
        if (current.prev!=null)
        {
            current = current.prev;


        }
    }

    void forward()
    {

    }

}