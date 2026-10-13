class mythread extends Thread{
    int taskNumber;
    mythread(int tasknumber){
        this.taskNumber = tasknumber;
    }
    public void run(){
        for(int i=0; i<=5; i++){
        System.out.println("Task " + taskNumber + " is Running");
        }
    }
}

//public class threadProgram{
 void main() throws InterruptedException {
    long startTime = System.currentTimeMillis();
    mythread t1 = new mythread(1);
    mythread t2 = new mythread(2);
    mythread t3 = new mythread(3);
    mythread t4 = new mythread(4);
    t1.start();
    t1.join();
    t2.start();
    t2.join();
    t3.start();
    t3.join();
    t4.start();
    t4.join();
    long endTime = System.currentTimeMillis();
    System.out.println(endTime-startTime);   
   }
