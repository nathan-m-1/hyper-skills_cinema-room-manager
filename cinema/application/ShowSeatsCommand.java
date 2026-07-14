package cinema.application;

import cinema.dominio.CinemaTheater;
import cinema.infrastructure.format.SeatsFormatter;
import cinema.infrastructure.ui.UserInterface;

public class ShowSeatsCommand implements MenuCommand {

    private final UserInterface ui;
    private final CinemaTheater cinema;
    private final SeatsFormatter seatsFormatter;

    public ShowSeatsCommand(UserInterface ui, CinemaTheater cinema, SeatsFormatter seatsFormatter) {
        this.ui = ui;
        this.cinema = cinema;
        this.seatsFormatter = seatsFormatter;
    }

    @Override
    public void execute() {
        String seatsFormated = seatsFormatter.format(cinema);
        ui.println(seatsFormated);
    }

    @Override
    public String description() {
        return "Show the seats";
    }
}
