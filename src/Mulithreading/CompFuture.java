package Mulithreading;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompFuture {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "Hello, world!";
        });

        System.out.println(future.get());

        CompletableFuture<Integer> future1=CompletableFuture.supplyAsync(()->addNumbers(2,3));
        CompletableFuture<Integer> future2=CompletableFuture.supplyAsync(()->multiplyNumbers(2,3));


        CompletableFuture<Void> results = CompletableFuture.allOf(future1, future2)
                .thenRun(()->{
            try {
                Integer addResult = future1.get();
                Integer multiplyResult = future2.get();
                throw new NullPointerException();
               // System.out.println(addResult+":"+multiplyResult);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (ExecutionException e) {
                e.printStackTrace();
            }
        }).exceptionally(e->{
                    System.out.println(e.getMessage());
                    return null;
                });
        CompletableFuture<Integer> res = CompletableFuture.allOf(future1, future2)
                .thenApply((x) -> {
                    Integer addResult = null;
                    Integer multiplyResult = null;
                    try {
                        addResult = future1.get();
                        multiplyResult = future2.get();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    } catch (ExecutionException e) {
                        e.printStackTrace();
                    }
                    return addResult + multiplyResult;
                });
        System.out.println("Result of combination:"+res.get());

        //results.get();
        //future.thenAccept(result -> System.out.println(result));
    }

    public static int addNumbers(int a, int b)
    {
        return a+b;
    }

    public static int multiplyNumbers(int a, int b)
    {
        return a*b;
    }
}
