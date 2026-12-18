public class p1 {
    static class Node{
        int value;
        Node next;
        Node prev;
    }
    
        static Node createDLL(){
            Node head =null, prev=null;
            for(int i=0;i<=5;i++){
                //create new node
                Node newNode =new Node();
                newNode.value=i*10;
                newNode.next=null;
                newNode.prev=null;
            if(head==null) head=newNode;
        if(prev!=null) prev.next=newNode;
    newNode.prev=prev;
    prev=newNode;
            }
        return head;
    }
    

    public static void main(String[] args) {
        Node head = createDLL();

        // Print the doubly linked list to verify
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
}


