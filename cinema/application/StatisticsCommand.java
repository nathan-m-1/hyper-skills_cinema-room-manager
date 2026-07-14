package cinema.application;

import cinema.dominio.CinemaTheater;
import cinema.dominio.pricing.TicketPriceCalculator;
import cinema.infrastructure.ui.UserInterface;

public class StatisticsCommand implements MenuCommand {

    UserInterface userInterface;
    CinemaTheater cinema;
    TicketPriceCalculator ticketPriceCalculator;

    public StatisticsCommand(UserInterface userInterface,  CinemaTheater cinema,  TicketPriceCalculator ticketPriceCalculator) {
        this.userInterface = userInterface;
        this.cinema = cinema;
        this.ticketPriceCalculator = ticketPriceCalculator;
    }

    @Override
    public void execute() {
        userInterface.printf("Number of purchased tickets: %d", cinema.purchasedTickets());
        userInterface.println("");
        userInterface.printf("Percentage: %.2f%%", cinema.occupiedSeatPercentage());
        userInterface.println("");
        userInterface.printf("Current income: $%d", cinema.currentIncome().toBigInteger());
        userInterface.println("");
        userInterface.printf("Total income: $%d", ticketPriceCalculator.calculateTotalIncome(cinema).toBigInteger());
        userInterface.println("");
    }

    @Override
    public String description() {
        return "Statistics";
    }
}