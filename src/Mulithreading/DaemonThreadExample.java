package Mulithreading;
class Thread6 extends Thread{

    @Override
    public void run() {
        System.out.println("Child Thread!!!");

    }
}
public class DaemonThreadExample {

    public static void main(String[] args) {
        Thread6 daemonThread=new Thread6();
        //Thread.currentThread().setDaemon(true);
        System.out.println("Executed by main thread!!!");
        daemonThread.setDaemon(true);
        daemonThread.start();
        System.out.println("Is it daemon thread:"+daemonThread.isDaemon());
    }
}
