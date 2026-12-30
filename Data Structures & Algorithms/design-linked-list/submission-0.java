class Node{
    int val;
    Node prev;
    Node next;
    public Node(int val){
        this.val = val;
        this.prev = null;
        this.next = null;
    }
}

public class MyLinkedList {
    private Node head;
    private Node tail;

    public MyLinkedList() {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head; 
    }
    
    public int get(int index) {
        Node cur = head.next;
        while(cur!=null && index > 0 ){
            cur=cur.next;
            index--;
        }
        if(cur!=null && cur!=tail && index == 0){
            return cur.val;
        }
        return -1;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        newNode.prev = head;
        newNode.next = head.next;

        head.next.prev = newNode;
        head.next = newNode;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        newNode.prev = tail.prev;
        newNode.next = tail;

        tail.prev.next = newNode;
        tail.prev = newNode;
    }
    
    public void addAtIndex(int index, int val) {
        Node cur = head.next;
        while(cur!=null && index > 0){
            cur=cur.next;
            index--;
        }
        if(cur!=null && index == 0){
            Node newNode = new Node(val);
            Node next = cur;
            Node prev = cur.prev;
            prev.next = newNode;
            next.prev = newNode;
            newNode.next = next;
            newNode.prev = prev;
        }
    }
    
    public void deleteAtIndex(int index) {
        Node cur = head.next;
        while(cur!=null && index > 0){
            cur = cur.next;
            index--;
        }
        if(cur!=null && cur!=tail && index == 0){
            Node next = cur.next;
            Node prev = cur.prev;
            next.prev = prev;
            prev.next = next;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */