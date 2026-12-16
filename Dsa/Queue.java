import java.util.Queue;

class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}
class queueExp{
    Node head=null;
    Node tail=null;
    void add(int d){
        Node New_node=new Node(d);
        if(head==null){
            head=tail=New_node;
            return ;
        }
        tail.next=New_node;
        tail=New_node;
    }
    void poll(){
        Node temp=head;
        head=head.next;
        temp.next=null;
    }
    void peek(){
        System.out.println(head.data);
    }
    void display(){
        System.out.println();
    }
}
public class queue{
    public static void main(String[] args) {
        queueExp q= new queueExp();
        q.add(1);
        q.add(2);
        q.add(3);

        q.peek();
    }
}
