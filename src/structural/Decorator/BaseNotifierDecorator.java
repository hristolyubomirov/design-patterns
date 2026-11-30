package structural.Decorator;

public abstract class BaseNotifierDecorator implements Notifier {


    protected final Notifier baseNotifier;

    public BaseNotifierDecorator(Notifier notifier){
        this.baseNotifier = notifier;
    }
    public void send(String message){
        baseNotifier.send(message);
    }
}
