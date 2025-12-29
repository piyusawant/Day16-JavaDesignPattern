// read worls example of Singletone (Thread safe - Bill Pugh Style )

package SingletonePattern;
import java.time.LocalDateTime;

class Logger
{
    private Logger()
    {

    }
    private static class LoggerHelper
    {
        private static final Logger INSTANCE = new Logger();
    }

    //global access point
    public static Logger getInstance()
    {
        return LoggerHelper.INSTANCE;
    }
    //business method
    public void log(String message)
    {
        System.out.println(LocalDateTime.now() + " : " + message);
    }

}
public class LoggerExp
{
    public static void main(String[] args)
    {
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();

        l1.log("Application Started..");
        l2.log("User Logged In");

        System.out.println("Same Instance : " + (l1 == l2));
    }
}
