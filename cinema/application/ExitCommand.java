package cinema.application;

import cinema.application.MenuCommand;
import cinema.presentation.ControlApplication;

public class ExitCommand implements MenuCommand {

    private final ControlApplication control;

    public ExitCommand(ControlApplication control) {
        this.control = control;
    }

    @Override
    public void execute() {
        control.stop();
    }

    @Override
    public String description() {
        return "Exit";
    }
}


