package consumers;

public class Consumer {

    public int meterId;
    public String name;
    public int load;

    public Consumer(int meterId,String name,int load){
        this.meterId = meterId;
        this.name = name;
        this.load = load;
    }

    public void display(){
        System.out.println("Meter ID: "+meterId);
        System.out.println("Name: "+name);
        System.out.println("Load: "+load+" KW");
    }
}