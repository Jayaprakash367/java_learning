class Node{
    int data;
    Node next;
    Node(int d){
        this.data=d;
    }
}
     // Insert At begining......
class Clk{
    Node head;
    Node tail;
  void insertAtBegining(int data){
    Node nn=new Node(data);
    if(head==null){
        head=nn;
        tail=nn;
        tail.next=head;
        return ;
    }
    nn.next=head;
    head=nn;
    tail.next=head;
}

  // Insert At End.....
void insertAtEnd(int data){
    
    Node nn=new Node(data);
    if(head==null){
        head=nn;
        tail=nn;
        tail.next=head;
        return ;
    }
    tail.next=nn;
    tail=nn;
    tail.next=head;
}
  //insert At postion.....
void insertAtpostion(int data,int postion){
    if(postion <1){
        System.out.println("Invalid postion");
        return ;
    }
    if (postion==1) {
        insertAtBegining(data);
        return;
    }
    if(head==null) return ;

    Node temp=head;

    for(int i=1;i<postion-1;i++){
        temp=temp.next;
        if(temp==head) return;
    }
    Node nn = new Node(data);
    nn.next=temp.next;
    temp.next=nn;
}

void display(){
    if(head==null){
        System.out.println("list is Empty");
        return ;
    }

    Node temp=head;
    
    do{
        System.out.print(temp.data +"->");
        temp=temp.next;
    }while(temp!=head);
    System.out.println("(connected with head)");
}

    //delete At Begining
    if()
}

public class circularlinkedlist {
    public static void main(String[] args) {
        Clk l=new Clk();

        l.insertAtBegining(10);
        l.insertAtBegining(20);
        l.insertAtBegining(30);
        l.insertAtBegining(40);
        

        l.insertAtEnd(10);
        l.insertAtEnd(20);
        l.insertAtEnd(30);
        l.insertAtEnd(40);
        
        l.insertAtpostion(15, 2);
        l.display();
    }
}
