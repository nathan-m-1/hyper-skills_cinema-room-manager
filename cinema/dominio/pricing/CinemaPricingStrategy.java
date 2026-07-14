package cinema.dominio.pricing;

import cinema.dominio.CinemaTheater;
import cinema.dominio.SeatSelection;

import java.math.BigDecimal;

public interface CinemaPricingStrategy {

    boolean supports(CinemaTheater cinema);
    BigDecimal calculateTotalIncome(CinemaTheater cinema);
    BigDecimal calculateCurrentIncome(CinemaTheater cinema);
    BigDecimal calculateTicketPrice(SeatSelection seatSelection, CinemaTheater cinema);
}
