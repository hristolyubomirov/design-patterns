package combined.ObserverCommandState.Command;

import combined.ObserverCommandState.smartlight.SmartLight;

public class TurnOnLightCommand implements Command{
    SmartLight smartLight;

    public TurnOnLightCommand(SmartLight smartLight){
        this.smartLight = smartLight;
    }

    @Override
    public void execute(){
        smartLight.turnOn();
        System.out.println("Turned On Light by Command");
    }




}
