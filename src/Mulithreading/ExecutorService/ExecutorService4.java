package Mulithreading.ExecutorService;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorService4 {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService= Executors.newFixedThreadPool(2);
        List<CallableTask> callableTasks = Arrays.asList(new CallableTask("A"), new CallableTask("B"), new CallableTask("C"));

        List<Future<String>> futures = executorService.invokeAll(callableTasks); //it would execute all the tasks and return list of futures
        for (Future<String> future:
        futures){
            System.out.println(future.get());
        }
        executorService.shutdown();
    }
}
