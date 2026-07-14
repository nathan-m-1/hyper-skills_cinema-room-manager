package cinema.presentation;

import cinema.application.MenuCommand;
import cinema.infrastructure.ui.UserInterface;

import java.util.LinkedHashMap;
import java.util.Map;

public class Menu {

    UserInterface ui;

    private final Map<Integer, MenuCommand> menuOptions;

    public Menu(UserInterface ui, Map<Integer, MenuCommand> menuOptions) {
        this.ui = ui;
        this.menuOptions = new LinkedHashMap<>(menuOptions);
    }

    public void showMenu() {
        menuOptions.forEach((option, command) -> {
           ui.println(option + ". " + command.description());
        });
    }

    public void execute(int option) {
        MenuCommand menuCommand = menuOptions.get(option);
        if (menuCommand != null) {
            menuCommand.execute();
        }
    }
}
