package SingletonePattern;

class ThreadSafeSingletone
{
    //volitile ensures visibility across threads
    private static volatile ThreadSafeSingletone instance;

    //step 2 private constructor
    private ThreadSafeSingletone()
    {
        System.out.println("ThreadSafeSingleton object created");
    }
    //step 3 public method to return instance
    public static ThreadSafeSingletone getInstance()
    {
        if(instance == null) //first check (no locking)
        {
            synchronized (ThreadSafeSingletone.class)
            {
                instance = new ThreadSafeSingletone();
            }
        }
        return instance;
    }
}
public class ThreadSafeSingletoneExp
{
    public static void main(String[] args)
    {
        Runnable task = () -> {
            ThreadSafeSingletone obj = ThreadSafeSingletone.getInstance();

            System.out.println(Thread.currentThread().getName() + " = " + obj);
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
    }
}
