package consumers;

public class ConsumerManager {

    private Consumer consumers[] = new Consumer[50];
    private int count = 0;

    // Add new consumer
    public void addConsumer(int id, String name, int load) {

        if(count == consumers.length){
            System.out.println("Consumer list full");
            return;
        }

        consumers[count] = new Consumer(id, name, load);
        count++;

        System.out.println("Consumer added successfully");
    }

    // Display all consumers
    public void displayConsumers() {

        if(count == 0){
            System.out.println("No consumers available");
            return;
        }

        for(int i = 0; i < count; i++){
            consumers[i].display();
            System.out.println();
        }
    }

    // Sort consumers by meterId (required for binary search)
    public void sortConsumers() {

        for(int i = 0; i < count - 1; i++){

            for(int j = i + 1; j < count; j++){

                if(consumers[i].meterId > consumers[j].meterId){

                    Consumer temp = consumers[i];
                    consumers[i] = consumers[j];
                    consumers[j] = temp;

                }
            }
        }
    }

    // Return consumer array
    public Consumer[] getConsumers(){
        return consumers;
    }

    // Return number of consumers
    public int getCount(){
        return count;
    }
}