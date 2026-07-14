package cinema.infrastructure.format;

import cinema.dominio.CinemaTheater;

public class SeatsFormatter {

    private static final String AVAILABLE_SEAT_SYMBOL = "S";
    private static final String RESERVED_SEAT_SYMBOL = "B";

    public String format(CinemaTheater cinema) {
        StringBuilder sb = new StringBuilder();

        sb.append("Cinema:").append(System.lineSeparator());
        sb.append(addColumnNumbers(cinema.seatsPerRow()));

        for (int row = 1; row <= cinema.rows(); row++) {
            sb.append(System.lineSeparator());
            sb.append(row).append(" ");
            for (int seat = 1; seat <= cinema.seatsPerRow(); seat++) {
                sb.append(cinema.isReservedSeat(row, seat) ? RESERVED_SEAT_SYMBOL : AVAILABLE_SEAT_SYMBOL).append(" ");
            }
        }
        return sb.toString();
    }

    private String addColumnNumbers(int rows) {
        StringBuilder sb = new StringBuilder();
        sb.append("  ");
        for (int i = 1; i <= rows; i++) {
            sb.append(i).append(" ");
        }
        return  sb.toString();
    }
}
