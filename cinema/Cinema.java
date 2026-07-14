package cinema;


import cinema.infrastructure.ui.UiConsole;
import cinema.infrastructure.ui.UserInput;
import cinema.infrastructure.ui.UserInterface;
import cinema.presentation.ControlApplication;
import cinema.principal.CinemaManager;

import java.util.Scanner;

public class Cinema {

    public static void main(String[] args) {
        CinemaManager cinemaManager = setUp();
        cinemaManager.start();
    }

    private static CinemaManager setUp(){

        ControlApplication controlApplication = new ControlApplication();
        UserInterface ui = new UiConsole(new Scanner(System.in));
        UserInput userInput = new UserInput(ui);

        return new CinemaManager(ui, controlApplication, userInput);
    }
}