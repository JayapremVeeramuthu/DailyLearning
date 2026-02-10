
import java.util.PriorityQueue;
import java.util.Scanner;


class priority {


public static void main(String[] args) {
    
    PriorityQueue <Integer> pq = new PriorityQueue <> ();

    Scanner sc = new Scanner(System.in);


    int n = sc.nextInt();

    for (int i= 0; i<n;i++)
    {
        pq.add(i);
    }
    // pq.add(40);       
    // pq.add(50);
    // pq.add(40);
    // pq.add(30);
    // pq.add(20);

    // while(!pq.isEmpty())
    // {
    //     System.out.println(pq.poll());
    // }


}


}