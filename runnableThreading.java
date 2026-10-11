class Runablethread1 implements Runnable{
      int i=0;
      public void run(){
      while(i<=5){
        System.out.println("this is thread1.");
        i++;
      }
    }
} 

class Runablethread2 implements Runnable{
    int i=0;
    public void run(){
    while(i<=5){
        System.out.println("This is thread2.");
        i++;
    }
}
}
public class runnableThreading {
    public static void main(String[] args){
Runablethread1 bullet1 = new Runablethread1();

Thread gun1 = new Thread(bullet1);

Runablethread2 bullet2 = new Runablethread2();
Thread gun2 = new Thread(bullet2);
gun1.start();
gun2.start();
    }
}
