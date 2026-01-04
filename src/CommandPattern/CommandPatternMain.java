package CommandPattern;

import CommandPattern.command.Command;
import CommandPattern.concreteCommands.LightOffCommand;
import CommandPattern.concreteCommands.LightOnCommand;
import CommandPattern.invoker.RemoteControl;
import CommandPattern.receiver.Light;

public class CommandPatternMain {
    public static void main(String[] args) {
        Light light = new Light();
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        RemoteControl remoteControl = new RemoteControl();
        remoteControl.setCommand(lightOn);
        remoteControl.pressButton();

        remoteControl.setCommand(lightOff);
        remoteControl.pressButton();
    }
}
