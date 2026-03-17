package outage;

class Node{

    int meterId;
    String reason;
    Node next;

    Node(int id,String r){
        meterId=id;
        reason=r;
        next=null;
    }
}

public class OutageHistory {

    Node head=null;

    public void addOutage(int id,String reason){

        Node newNode=new Node(id,reason);

        newNode.next=head;
        head=newNode;

        System.out.println("Outage recorded");
    }
}