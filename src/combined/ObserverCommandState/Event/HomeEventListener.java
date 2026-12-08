package combined.ObserverCommandState.Event;

import combined.ObserverCommandState.Command.Command;
import combined.ObserverCommandState.Command.CommandInvoker;
import combined.ObserverCommandState.Command.TurnOnLightCommand;

public class HomeEventListener {
    private final CommandInvoker invoker;
    private final TurnOnLightCommand lightOnCommand;

    public HomeEventListener(CommandInvoker invoker, TurnOnLightCommand lightOnCommand) {
        this.invoker = invoker;
        this.lightOnCommand = lightOnCommand;
    }


    public void onEvent(MotionDetectedEvent event) {
        invoker.executeCommand(lightOnCommand);
    }
}