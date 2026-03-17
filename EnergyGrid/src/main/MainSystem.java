package main;

import consumers.*;
import faults.*;
import java.util.Scanner;
import loadswitch.*;
import network.*;
import outage.*;
import priority.*;

public class MainSystem {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        ConsumerManager cm=new ConsumerManager();
        OutageHistory oh=new OutageHistory();
        LoadSwitchStack ls=new LoadSwitchStack();
        FaultQueue fq=new FaultQueue();
        PriorityFaultManager pm=new PriorityFaultManager();
        HashNetwork hn=new HashNetwork();

        int choice=0;

        while(choice!=10){

            System.out.println("\n==== ENERGY GRID MENU ====");
            System.out.println("1 Add Consumer");
            System.out.println("2 Display Consumers");
            System.out.println("3 Meter Lookup");
            System.out.println("4 Add Outage");
            System.out.println("5 Load Switch");
            System.out.println("6 Report Fault");
            System.out.println("7 Process Fault");
            System.out.println("8 Add Priority Fault");
            System.out.println("9 Network Mapping");
            System.out.println("10 Exit");

            choice=sc.nextInt();

            switch(choice){

                case 1:

                    System.out.print("MeterID:");
                    int id=sc.nextInt();

                    sc.nextLine();

                    System.out.print("Name:");
                    String name=sc.nextLine();

                    System.out.print("Load:");
                    int load=sc.nextInt();

                    cm.addConsumer(id,name,load);
                    break;


                case 2:

                    cm.displayConsumers();
                    break;


              case 3:

    System.out.print("Enter Meter ID: ");
    int sid = sc.nextInt();

    cm.sortConsumers();   // important for binary search

   Consumer result = MeterLookup.search(
        cm.getConsumers(),
        cm.getCount(),
        sid
);

    if(result != null)
        result.display();
    else
        System.out.println("Consumer not found");

    break;


             case 4:

    System.out.print("MeterID: ");
    int oid = sc.nextInt();

    cm.sortConsumers();

    Consumer oc = MeterLookup.search(cm.getConsumers(), cm.getCount(), oid);

    if(oc == null)
    {
        System.out.println("Invalid MeterID");
        break;
    }

    sc.nextLine();

    System.out.print("Reason: ");
    String r = sc.nextLine();

    oh.addOutage(oid, r);

    System.out.println("Outage recorded");

    break;


             case 5:

    System.out.print("MeterID: ");
    int mid = sc.nextInt();

    cm.sortConsumers();

    Consumer lc = MeterLookup.search(cm.getConsumers(), cm.getCount(), mid);

    if(lc == null)
    {
        System.out.println("Invalid MeterID");
        break;
    }

    ls.push(mid);

    System.out.println("Load switch recorded");

    break;

               case 6:

    System.out.print("MeterID: ");
    int fid = sc.nextInt();

    cm.sortConsumers();

    Consumer fc = MeterLookup.search(cm.getConsumers(), cm.getCount(), fid);

    if(fc == null)
    {
        System.out.println("Invalid MeterID");
        break;
    }

    sc.nextLine();

    System.out.print("Fault: ");
    String f = sc.nextLine();

    fq.enqueue(fid, f);

    System.out.println("Fault added to queue");

    break;


                case 7:

                    fq.processFault();
                    break;

case 8:

    System.out.print("MeterID: ");
    int pid = sc.nextInt();

    sc.nextLine();

    System.out.print("Fault description: ");
    String fault = sc.nextLine();

    pm.insertFault(pid, fault);

    pm.display();

    

    break;

              case 9:

    System.out.print("MeterID: ");
    int nid = sc.nextInt();

    cm.sortConsumers();

    Consumer nc = MeterLookup.search(cm.getConsumers(), cm.getCount(), nid);

    if(nc == null)
    {
        System.out.println("Invalid MeterID");
        break;
    }

    sc.nextLine();

    System.out.print("Feeder: ");
    String feeder = sc.nextLine();

    hn.insert(nid, feeder);

    System.out.println("Network mapping added");

    break;
            }
        }

        sc.close();
    }
}