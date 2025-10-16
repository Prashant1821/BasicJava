package Mulithreading;
class ThreadApp extends Thread{
    public void run(){
        System.out.println("run method Executed by thread:"+Thread.currentThread().getName());
        System.out.println("Thread Group of thread:"+Thread.currentThread().getThreadGroup());
    }

    //If we make start() method here our thread will not be created and it'll be called by main thread only
    //for our thread to be created we have to place super.start() in below
    public void start(){
       super.start();
        System.out.println("start method executed by thread:"+Thread.currentThread().getName());
    }
}

public class ThreadDemo1 {
    public static void main(String[] args) {
        ThreadApp app=new ThreadApp();
        System.out.println("main executed by thread:"+Thread.currentThread().getName());
        app.run();
        //Settng Thread name
        app.setName("Child Thread");
        app.start();
        //app.start();//We are trying to restart thread so java.lang.IllegalThreadStateException will come

    }
}
