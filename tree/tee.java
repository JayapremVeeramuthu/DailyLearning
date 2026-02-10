class Node {

    int data;
    Node left,right;


    Node(int data){
        this.data = data;
       

    }

     static Node insert (Node root , int key ) {
        
        if (root==null)
        return new Node (key);

        if (key <root.data)
        {
           root.left = insert(root.left,key); 
        }
        else if (key>root.data)
        {
            root.right = insert(root.right,key);
        }

        return root;


        

    }

    static void inorder (Node root , int key)
    {
        if (root==null)
        return;

        inorder (root.left , key);

        System.out.println(root.data + " ");
    }


}