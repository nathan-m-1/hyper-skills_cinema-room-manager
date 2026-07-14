package cinema.application;

import cinema.dominio.CinemaTheater;
import cinema.dominio.SeatSelection;
import cinema.dominio.pricing.TicketPriceCalculator;
import cinema.infrastructure.ui.UserInput;
import cinema.infrastructure.ui.UserInterface;

import java.math.BigDecimal;

public class BuyTicketCommand implements MenuCommand{

    private final UserInterface ui;
    private final UserInput userInput;
    private final CinemaTheater cinema;
    TicketPriceCalculator ticketPriceCalculator;

    public BuyTicketCommand(UserInterface ui, UserInput userInput, CinemaTheater cinema,
                            TicketPriceCalculator ticketPriceCalculator) {
        this.userInput = userInput;
        this.ui = ui;
        this.cinema = cinema;
        this.ticketPriceCalculator = ticketPriceCalculator;
    }

    @Override
    public void execute() {
        int rowSelected = 0;
        int seatSelected = 0;

        boolean seatReserved = true;
        while (seatReserved ) {
            rowSelected = userInput.askRow();
            seatSelected = userInput.askSeat();

            if(!cinema.isValidSeat(rowSelected, seatSelected)) {
                ui.println("");
                ui.println("Wrong input!");
                ui.println("");
            } else if(cinema.isReservedSeat(rowSelected, seatSelected)) {
                ui.println("");
                ui.println("That ticket has already been purchased!");
                ui.println("");
            } else {
                seatReserved = false;
            }
        }

        SeatSelection seatSelection = new SeatSelection(rowSelected, seatSelected);
        BigDecimal ticketPrice = ticketPriceCalculator.calculateTicketPrice(cinema, seatSelection);
        cinema.reserveSeat(seatSelection, ticketPrice);

        ui.println("");
        ui.printf("Ticket price: $%.0f\n", ticketPrice);
    }

    @Override
    public String description() {
        return "Buy a ticket";
    }
}
