package Mulithreading;
class Railways{
     synchronized void ticketBooking(int noOfTickets) {
         for (int i=0;i<3;i++){
             System.out.println("Session:"+i+" for customer:"+Thread.currentThread().getName());
             System.out.println("No of Tickets:"+noOfTickets+" by customer:"+Thread.currentThread().getName());
         }
     }
     void displayTicketStatus(String ticketNo){
        for (int i=0;i<3;i++) {

            System.out.println("Status of ticketNo:" + ticketNo + " for Customer:" + Thread.currentThread().getName());
        }
    }
    static synchronized void mealBooking(String mealName){
        for (int i=0;i<3;i++) {

            System.out.println("Meal:" + mealName + " booked for Customer:" + Thread.currentThread().getName());
        }
    }
}
class  Thread1 extends Thread{
    Railways railways;
    int noOfTickets;
    String ticketNo;
    public Thread1(Railways railways,int noOfTickets,String ticketNo){
        this.railways=railways;
        this.noOfTickets=noOfTickets;
        this.ticketNo=ticketNo;
    }
    @Override
    public void run() {
        railways.ticketBooking(noOfTickets);
        railways.displayTicketStatus(ticketNo);

    }
}

class  Thread2 extends Thread{
    Railways railways;
    int noOfTickets;
    String ticketNo;
    public Thread2(Railways railways,int noOfTickets,String ticketNo){
        this.railways=railways;
        this.noOfTickets=noOfTickets;
        this.ticketNo=ticketNo;
    }
    @Override
    public void run() {
        railways.ticketBooking(noOfTickets);
        railways.displayTicketStatus(ticketNo);
    }
}

class  Thread3 extends Thread{
    String meal;
    public Thread3(String meal){
        this.meal=meal;
    }
    @Override
    public void run() {
        Railways.mealBooking(meal);
    }
}

class  Thread4 extends Thread{
    String meal;
    public Thread4(String meal){
        this.meal=meal;
    }
    @Override
    public void run() {
        Railways.mealBooking(meal);
    }
}

public class SynchronizedExample {
    public static void main(String[] args) {
        Railways railways=new Railways();
        Thread1 thread1=new Thread1(railways,4,"TicketThread1");
        Thread2 thread2=new Thread2(railways,6,"TicketThread2");
        Thread3 thread3=new Thread3("Beer");
        Thread4  thread4=new Thread4("Roasted Chicken");
        thread1.setName("Customer1");
        thread2.setName("Customer2");
        thread3.setName("Customer3");
        thread4.setName("Customer4");
        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();

    }
}
