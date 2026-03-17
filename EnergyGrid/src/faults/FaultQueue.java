package faults;

public class FaultQueue {

    int meter[] = new int[20];
    String fault[] = new String[20];

    int front=0;
    int rear=-1;

    public void enqueue(int id,String f){

        if(rear==19){
            System.out.println("Queue full");
            return;
        }

        rear++;

        meter[rear]=id;
        fault[rear]=f;

        System.out.println("Fault reported");
    }

    public void processFault(){

        if(front>rear){
            System.out.println("No faults");
            return;
        }

        System.out.println("Processing fault for meter "
                +meter[front]+" : "+fault[front]);

        front++;
    }
}