package cinema.infrastructure.ui;

import cinema.infrastructure.ui.UserInterface;

import java.util.Scanner;

public class UiConsole implements UserInterface {

    Scanner scanner;

    public UiConsole(Scanner scanner){
        this.scanner = scanner;
    }

    @Override
    public String readLine() {
        return scanner.nextLine();
    }

    @Override
    public void print(String message) {
        System.out.print(message);
    }

    @Override
    public void println(String message) {
        System.out.println(message);
    }

    @Override
    public void printf(String message, Object... args) {
        System.out.printf(message, args);
    }
}
