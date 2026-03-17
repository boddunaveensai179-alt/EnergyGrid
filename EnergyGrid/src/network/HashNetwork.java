package network;

public class HashNetwork {

    int meter[] = new int[20];
    String feeder[] = new String[20];

    public void insert(int id,String f){

        int index=id%20;

        meter[index]=id;
        feeder[index]=f;

        System.out.println("Network mapping added");
    }
}