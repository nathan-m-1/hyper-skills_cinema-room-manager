package cinema.principal;

import cinema.application.*;
import cinema.dominio.CinemaTheater;
import cinema.dominio.pricing.*;
import cinema.infrastructure.format.SeatsFormatter;
import cinema.infrastructure.ui.UiConsole;
import cinema.infrastructure.ui.UserInput;
import cinema.infrastructure.ui.UserInterface;
import cinema.presentation.ControlApplication;
import cinema.presentation.Menu;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class CinemaManager {

    private final ControlApplication control;
    private final UserInterface userInterface;
    private final UserInput userInput;

    public CinemaManager(UserInterface userInterface, ControlApplication control, UserInput userInput) {
        this.control = control;
        this.userInterface = userInterface;
        this.userInput = userInput;
    }

    public void start(){
        CinemaTheater cinema = buildCinema();
        Menu menu = buildMenu(cinema);

        while(control.isRunning()) {
            userInterface.println("");
            menu.showMenu();
            int menuOption = userInput.askOption();
            userInterface.println("");
            menu.execute(menuOption);
        }
    }

    private CinemaTheater buildCinema(){
        UserInput userInput = new UserInput(userInterface);
        int totalRows = userInput.askNumberOfRows();
        int seatsPerRow = userInput.askNumberOfSeatsPerRow();
        return new CinemaTheater(totalRows, seatsPerRow);
    }

    private Menu buildMenu(CinemaTheater  cinema){
        UserInterface userInterface = new UiConsole(new Scanner(System.in));
        Map<Integer, MenuCommand> menuCommands = buildCommands(cinema, userInterface);
        return new Menu(userInterface, menuCommands);
    }

    private Map<Integer, MenuCommand> buildCommands(CinemaTheater cinema, UserInterface userInterface) {
        TicketPricingStrategyFactory strategyFactory = buildPricingStrategyFactory();
        TicketPriceCalculator ticketPriceCalculator = new TicketPriceCalculator(strategyFactory);
        Map<Integer, MenuCommand> menuCommands = new LinkedHashMap<>();
        ShowSeatsCommand showSeatsCommand = new ShowSeatsCommand(userInterface, cinema, new SeatsFormatter());
        BuyTicketCommand buyTicketCommand = buildBuyTicketCommand(cinema, userInterface, ticketPriceCalculator);
        StatisticsCommand statisticsCommand = new StatisticsCommand(userInterface, cinema, ticketPriceCalculator);
        ExitCommand exitCommand = new ExitCommand(control);
        menuCommands.put(1, showSeatsCommand);
        menuCommands.put(2, buyTicketCommand);
        menuCommands.put(3, statisticsCommand);
        menuCommands.put(0, exitCommand);
        return menuCommands;
    }

    private static BuyTicketCommand buildBuyTicketCommand(CinemaTheater cinema, UserInterface userInterface, TicketPriceCalculator ticketPriceCalculator) {
        UserInput userInput = new UserInput(userInterface);
        return new BuyTicketCommand(userInterface, userInput, cinema, ticketPriceCalculator);
    }

    private static TicketPricingStrategyFactory buildPricingStrategyFactory() {
        List<CinemaPricingStrategy> strategies = List.of(
                new SmallCinemaPricingStrategy(),
                new LargeCinemaPricingStrategy()
        );
        return new TicketPricingStrategyFactory(strategies);
    }

}
