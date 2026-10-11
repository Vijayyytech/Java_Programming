class mythread1 extends Thread{
      public void run(){
        int i=0;
        while(i<=10){
System.out.println("Hi ! I am thread first.");
System.out.println("I am happy jii.");
i++;
      }
    }
}

class mythread2 extends Thread{
    public void run(){
        int i=0;
        while(i<=10){
        System.out.println("I am thread second.");
        System.out.println("I am sad jii.");
        i++;
    }
}
}
public class multiThreding{
    public static void main(String[] args) {

        mythread1 t1 = new mythread1();
        mythread2 t2 = new mythread2();

        t1.start();
        t2.start();
    }
}