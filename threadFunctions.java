class mythreadA extends Thread{
    public void run(){
        for(int i=0; i<6; i++){
            if(i == 3){
                Thread.yield();
            }
            System.out.println("Thread A"+ i + " is running.");
        }
        System.out.println("Thread A is running.");
    }
}

class mythreadB extends Thread{
    public void run(){
        for(int j=0; j<6; j++){
            if(j == 2){
                interrupt();
            }
            System.out.println("Thread B"+ j + " is running.");
        }
        System.out.println("Thread B is running.");
    }
}

class mythreadC extends Thread{
    public void run(){
        for(int k=0; k<6; k++){
            try{
            if(k == 3){
                sleep(10000);
            }
        }
        catch(Exception e){ }
            System.out.println("Thread C"+ k + " is running.");
        }
         System.out.println("Thread C is running.");
    }
}

void main(){
    mythreadA t1 = new mythreadA();
    mythreadB t2 = new mythreadB();
    mythreadC t3 = new mythreadC();
    t1.start();
    t2.start();
    t3.start();
    System.out.println("Main thread completed.");
}