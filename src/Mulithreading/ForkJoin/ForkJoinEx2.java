package Mulithreading.ForkJoin;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

/*In the Java Fork/Join Framework, both RecursiveAction and RecursiveTask are abstract classes used to represent tasks in
        a divide-and-conquer strategy, but they differ mainly in whether they return a result*/

/*
How It Works:
        - Explicit fork() and join():
        When you write a recursive divide-and-conquer task (especially in a RecursiveTask that returns a value),
        you might explicitly call fork() on one subtask to schedule it asynchronously, then call compute() (or execute another subtask)
        on the other part, and finally use join() to wait for the forked task's result. This gives you fine-grained control over
        how the tasks are executed in parallel.
        - Using invokeAll():
        In many cases with a RecursiveAction where no result is ultimately required, you can simply use invokeAll(task1, task2).
         This method forks both tasks and then waits for both to complete internally. It’s just a shorthand that simplifies
          your code and reduces boilerplate.

*/


public class ForkJoinEx2 extends RecursiveAction {
    private static final int THRESHOLD=2;
    private final int start;
    private final int end;

    public ForkJoinEx2(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        if(end-start<THRESHOLD)
        {
            for (int i=start;i<end;i++)
            {
                System.out.println(i);
            }
        }
        else
        {
            int mid=start+(end-start)/2;
            ForkJoinEx2 leftTask=new ForkJoinEx2(start,mid);
            ForkJoinEx2 rightTask=new ForkJoinEx2(mid,end);
            /*leftTask.fork();
            rightTask.compute();
            leftTask.join();*/
            invokeAll(leftTask,rightTask);
        }
    }

    public static void main(String[] args) {
        ForkJoinPool pool=new ForkJoinPool();
        ForkJoinEx2 action=new ForkJoinEx2(0,10);
        pool.invoke(action);
    }
}
