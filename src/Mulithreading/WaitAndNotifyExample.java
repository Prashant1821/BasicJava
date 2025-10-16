package Mulithreading;

class Thread7 extends Thread{
    int numberOfTickets;
    int totalAmount=0;
    public Thread7(int number){
        this.numberOfTickets=number;

    }
    @Override
    public void run() {

        synchronized (this) {
            for (int i = 0; i < numberOfTickets; i++) {
                totalAmount += 100;
            }
            notify();
        }

    }
}
public class WaitAndNotifyExample {
    public static void main(String[] args) throws InterruptedException {
        Thread7 thread=new Thread7(5);
        thread.start();
        //System.out.println("Total Price Of tickets:"+thread.totalAmount);//This line is executed by main thread
        synchronized (thread){
            thread.wait();
            System.out.println("Total Price Of tickets:"+thread.totalAmount);
        }


    }
}
