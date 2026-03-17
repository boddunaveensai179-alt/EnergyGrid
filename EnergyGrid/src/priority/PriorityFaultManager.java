package priority;

class PriorityFault
{
    int meterId;
    String fault;
    int priority;

    PriorityFault(int id, String f, int p)
    {
        meterId = id;
        fault = f;
        priority = p;
    }
}

public class PriorityFaultManager {

    PriorityFault heap[] = new PriorityFault[50];
    int size = 0;

    public void insertFault(int id, String fault)
    {
        int priority;

        // Automatic priority detection
        if(fault.toLowerCase().contains("emergency"))
            priority = 1;
        else
            priority = 2;

        heap[size] = new PriorityFault(id, fault, priority);
        size++;

        sort();   // simple priority sort
    }

    void sort()
    {
        for(int i=0;i<size;i++)
        {
            for(int j=i+1;j<size;j++)
            {
                if(heap[i].priority > heap[j].priority)
                {
                    PriorityFault temp = heap[i];
                    heap[i] = heap[j];
                    heap[j] = temp;
                }
            }
        }
    }

    public void display()
    {
        for(int i=0;i<size;i++)
        {
            System.out.println(
                "MeterID: "+heap[i].meterId+
                " Fault: "+heap[i].fault+
                " Priority: "+heap[i].priority
            );
        }
    }
}