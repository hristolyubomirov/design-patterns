package structural.Decorator;

public class WhatsappDecorator extends BaseNotifierDecorator {

    public WhatsappDecorator(Notifier notifier){
        super(notifier);
    }

    @Override
    public void send(String message){
        super.send(message);
        this.sendWhatsappMSG(message);
    }

    private void sendWhatsappMSG(String message) {
        System.out.println("Whatsapp message: " + message);
    }
}
