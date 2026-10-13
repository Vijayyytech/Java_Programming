class mythread extends Threads{
    public mythread(String msg){
        Super(msg);
    }
}

public class threadConstructors{
    public void run(){
        int i=0;
        while(i<5){
            System.out.println("I am threadClass.");
            i++;
        }
    }
    public static void main(String[] args){
        mythread t1 = new mythread("vijju");
        t1.start();
    }
}