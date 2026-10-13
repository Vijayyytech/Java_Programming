class mythread extends Thread{
    public void run(){
        System.out.println("Thread is Running.");
    }
}

void main() throws InterruptedException{
    mythread t1 = new mythread();
    System.out.println(t1.getState());
    t1.start();
    t1.join();
    System.out.println(t1.getState());
}