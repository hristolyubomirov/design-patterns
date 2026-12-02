package combined.ObserverCommandState.smartlight;

public class OnState implements LightState{

    @Override
    public void turnOn(SmartLight smartLight){
        System.out.println("Already turned ON");
    }

    @Override
    public void turnOff(SmartLight smartLight){
        smartLight.setState(new OffState());
        System.out.println("Light turned OFF");

    }

}
