package cinema.dominio.pricing;

import cinema.dominio.CinemaTheater;
import cinema.dominio.SeatSelection;

import java.math.BigDecimal;

public class SmallCinemaPricingStrategy implements CinemaPricingStrategy {

    private static final double PRICE_PER_SEAT = 10.0;

    @Override
    public boolean supports(CinemaTheater cinema) {
        return !cinema.isLarge();
    }

    @Override
    public BigDecimal calculateTotalIncome(CinemaTheater cinema) {
        return new BigDecimal(cinema.capacity() * PRICE_PER_SEAT);
    }

    @Override
    public BigDecimal calculateCurrentIncome(CinemaTheater cinema) {
        return cinema.currentIncome();
    }

    @Override
    public BigDecimal calculateTicketPrice(SeatSelection seatSelection, CinemaTheater cinema) {
        return BigDecimal.valueOf(PRICE_PER_SEAT);
    }
}
