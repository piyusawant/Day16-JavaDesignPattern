package ObserverPattern;
import java.util.ArrayList;
import java.util.List;

interface Observer
{
    void update(String message);
}

interface Subject
{
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers();
}

class NotificationService implements Subject {

    private List<Observer> observers = new ArrayList<>();
    private String message;

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void setMessage(String message) {
        this.message = message;
        notifyObservers();
    }

    @Override
    public void notifyObservers() {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }
}
class EmailObserver implements Observer {

    private String email;

    public EmailObserver(String email) {
        this.email = email;
    }

    @Override
    public void update(String message) {
        System.out.println("Email sent to " + email + ": " + message);
    }
}

class SmsObserver implements Observer {

    private String phone;

    public SmsObserver(String phone) {
        this.phone = phone;
    }

    @Override
    public void update(String message) {
        System.out.println("SMS sent to " + phone + ": " + message);
    }
}

class PushObserver implements Observer {

    private String deviceId;

    public PushObserver(String deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public void update(String message) {
        System.out.println("Push sent to device " + deviceId + ": " + message);
    }
}




public class ObserverExp
{
    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        Observer email = new EmailObserver("user@gmail.com");
        Observer sms = new SmsObserver("9876543210");
        Observer push = new PushObserver("device123");

        service.registerObserver(email);
        service.registerObserver(sms);
        service.registerObserver(push);

        service.setMessage("Your order has been shipped!");

        System.out.println("---- Removing SMS Observer ----");

        service.removeObserver(sms);

        service.setMessage("Your order has been delivered!");
    }

}
