package LinkedList;

public class Linkedll {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data = data;
            this.next = null;
        }
    }
        public static Node head;
        public static Node tail;
    
        public void addFirst(int data){
            Node newNode = new Node(data);//create a newNode
            if(head == null){
                head = tail = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }
        public static void main(String[] args) {
            Linkedll ll = new Linkedll();
            ll.addFirst(2);
            ll.addFirst(1);
        }
    
}
