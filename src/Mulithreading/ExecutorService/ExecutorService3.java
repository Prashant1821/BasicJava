package Mulithreading.ExecutorService;

import java.util.concurrent.*;


//We are creating a callable task
class CallableTask implements Callable<String>{

    String name;

    public CallableTask(String name) {
        this.name = name;
    }

    @Override
    public String call() throws Exception {
        Thread.sleep(2000);
        return "Hello "+name;
    }
}
public class ExecutorService3 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService= Executors.newFixedThreadPool(2);
        //We execute callable task using submit method of ExecutorService
        //It returns a Future object which is a promise that it'll return the result of execution of the given task in later time
        Future<String> helloMessage = executorService.submit(new CallableTask("Prashant"));
        System.out.println("Callable Task called");
        String message = helloMessage.get();//On future we call get method,
        // get method wait till the task is completed execution and results are returned and until then the next lines will not be executed
        System.out.println("Message:"+message);
        System.out.println("Main method completed");
        executorService.shutdown();
    }
}
