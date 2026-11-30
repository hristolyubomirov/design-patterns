package structural.Decorator;

public class SmsDecorator extends BaseNotifierDecorator {

    public SmsDecorator(Notifier notifier){
        super(notifier);
    }
    public void send(String message){
        super.send(message);
        this.sendSms(message);
    }

    private void sendSms(String message){
        System.out.println("SMS: " + message);
    }
}
