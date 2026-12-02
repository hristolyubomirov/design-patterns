package combined.ObserverCommandState.smartlight;

public class OffState implements LightState{


    @Override
    public void turnOn(SmartLight smartLight){
        smartLight.setState(new OnState());
        System.out.println("Light turned ON");
    }

    @Override
    public void turnOff(SmartLight smartLight){
        System.out.println("Already turned OFF");
    }
}
