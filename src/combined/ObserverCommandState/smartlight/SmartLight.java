package combined.ObserverCommandState.smartlight;

public class SmartLight {

    private LightState lightState;

    public SmartLight(){
        this.lightState = new OffState();
        System.out.println("New light added. Turned off by default");
    }
    public void turnOn(){
            lightState.turnOn(this);
    }

    public void turnOff(){
        lightState.turnOff(this);
    }

    protected void setState(LightState state) {
        this.lightState = state;
    }
}
