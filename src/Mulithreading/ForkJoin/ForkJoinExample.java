package Mulithreading.ForkJoin;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;
/*The Fork/Join Pool in Java is a framework that makes it easy to split up a big task into many smaller ones, process those
 tasks simultaneously, and then combine their results. Think of it like a team of workers who take a large job,
 divide it into chunks, work on each chunk at the same time, and then share their progress to finish the whole job faster.

 Imagine you have a huge stack of papers that you need to count. Instead of counting every paper by yourself,
 you split the stack into smaller piles and give each pile to a friend. Each friend counts their pile and
  then you add all their counts together to get the total.
In the world of programming, the Fork/Join Pool works in a similar way: it "forks" (splits) a task into sub-tasks,
processes them in parallel, and then "joins" (combines) the results.

 */

/*Suppose you have an array of numbers and you want to calculate the total sum. Instead of using one thread to go through all numbers,
        you can split the array into parts, sum each part at the same time, and then add those sub-totals together.
        Below is an example using the fork/join framework with a task that extends RecursiveTask<Long>.*/

public class ForkJoinExample extends RecursiveTask<Long> {
    private static final int THRESHOLD=1000;
    private final int[] arr;
    private final int start;
    private final int end;

    public ForkJoinExample(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }
    @Override
    protected Long compute() {
        int length=end-start;

        //Base case
        if(length<THRESHOLD)
        {
            long sum=0;
            for (int i=start;i<end;i++)
            {
                sum+=arr[i];
            }
            return sum;
        }
        else {
            int mid = start + length / 2;
            ForkJoinExample leftTask = new ForkJoinExample(arr, start, mid);
            ForkJoinExample rightTask = new ForkJoinExample(arr, mid, end);

            // "Fork" the left task: start it in a separate thread
            leftTask.fork();

            // Compute the right task in the current thread
            Long rightResult = rightTask.compute();

            // "Join" the left task: wait for its result
            Long leftResult = leftTask.join();

            //Combine result
            return rightResult+leftResult;
        }
    }

    public static void main(String[] args) {
        int size=1000000;
        int[] arr=new int[size];
        for (int i=0;i<size;i++)
        {
            arr[i]=1;
        }

        ForkJoinPool pool=new ForkJoinPool();
        ForkJoinExample asyncTask=new ForkJoinExample(arr,0,arr.length);
        Long result = pool.invoke(asyncTask);
        System.out.println("Sum is:"+result);
    }
}
