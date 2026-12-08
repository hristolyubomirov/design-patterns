package combined.ObserverCommandState.Command;

public class CommandInvoker {


    //executeCommand(command)
    public void executeCommand(Command command){
        command.execute();
        System.out.println("Execute command through invoker");
    }
}
