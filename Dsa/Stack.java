class Node{
    int data;
    Node next;
    Node(int d){
        data=d;
        next=null;
    }
}
class StackExp{
    Node head=null;
    void push(int d){
        Node New_node=new Node(d);
        if(head==null){
            head=New_node;
            return ;
        }
        New_node.next=head;
        head=New_node;
    }
    void pop(){
        Node temp=head;
        head=head.next;
        temp.next=null;
    }
    void peek(){
        System.out.println(head.data);
    }
}
public class Stack{
    public static void main(String[] args) {
        StackExp s= new StackExp();
        s.push(1);
        s.push(2);
        s.push(3);

        s.peek();
    }
}
