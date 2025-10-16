package Mulithreading.ExecutorService;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorService5 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executorService= Executors.newFixedThreadPool(2);
        List<CallableTask> callableTasks = Arrays.asList(new CallableTask("A"), new CallableTask("B"), new CallableTask("C"));

        String result = executorService.invokeAny(callableTasks);//In this invokeAny() we can pass a list of task and it returns the result of that task which is finished faster
        System.out.println(result);
        executorService.shutdown();
    }
}
