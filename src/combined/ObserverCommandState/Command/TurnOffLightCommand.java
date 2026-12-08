package combined.ObserverCommandState.Command;

import combined.ObserverCommandState.smartlight.SmartLight;

public class TurnOffLightCommand implements Command{

    SmartLight smartLight;
    public TurnOffLightCommand(SmartLight smartLight){
        this.smartLight = smartLight;
    }

    @Override
    public void execute(){
        smartLight.turnOff();
        System.out.println("Light Off by Command");
    }

}
