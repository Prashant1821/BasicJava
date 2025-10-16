package Mulithreading;

class ThreadApp5 extends Thread{
    @Override
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println("run executed by:"+Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
public class JoinExample {
    public static void main(String[] args) throws InterruptedException {
        ThreadApp5 thread1=new ThreadApp5();
        thread1.start();
        thread1.join();//This line will be executed by main thread so main thread will wait till completion of job of Thread-0
        for (int i=0;i<5;i++){
            System.out.println("Main method executed by:"+Thread.currentThread().getName());
        }
    }
}
