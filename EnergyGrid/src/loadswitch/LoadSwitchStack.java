package loadswitch;

public class LoadSwitchStack {

    int stack[] = new int[20];
    int top=-1;

    public void push(int meterId){

        if(top==19){
            System.out.println("Stack full");
            return;
        }

        stack[++top]=meterId;

        System.out.println("Load switched for consumer "+meterId);
    }

    public void undoSwitch(){

        if(top==-1){
            System.out.println("No operations");
            return;
        }

        int id=stack[top--];

        System.out.println("Undo switch for consumer "+id);
    }
}