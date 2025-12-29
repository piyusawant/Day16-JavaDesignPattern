package SingletonePattern;
class BasicSingleton
{
    //static instance step 1
    private static BasicSingleton instance;

    //step 2 private constructor
    private BasicSingleton()
    {
        System.out.println("BasicSingleton object created");
    }

    //step 3 public method to return instance
    public static BasicSingleton getInstance()
    {
        if(instance == null)
        {
            instance = new BasicSingleton();
        }
        return instance;
    }
}
public class BasicSingletoneExp
{
    public static void main(String[] args)
    {
        BasicSingleton obj1 = BasicSingleton.getInstance();
        BasicSingleton obj2 = BasicSingleton.getInstance();

        System.out.println(obj1);
        System.out.println(obj2);

        System.out.println("Same Object : " + (obj1 == obj2));
    }
}
