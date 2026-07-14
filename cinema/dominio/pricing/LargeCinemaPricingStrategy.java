package cinema.dominio.pricing;

import cinema.dominio.CinemaTheater;
import cinema.dominio.SeatSelection;

import java.math.BigDecimal;

public class LargeCinemaPricingStrategy implements CinemaPricingStrategy {

    private static final BigDecimal HIGH_PRICE_PER_SEAT = BigDecimal.valueOf(10.0);
    private static final BigDecimal LOW_PRICE_PER_SEAT = BigDecimal.valueOf(8.0);

    @Override
    public boolean supports(CinemaTheater cinema) {
        return cinema.isLarge();
    }

    @Override
    public BigDecimal calculateTotalIncome(CinemaTheater cinema) {
        int halfFrontRows = cinema.rows() / 2;
        int frontSeats = halfFrontRows * cinema.seatsPerRow();

        int backFrontRows = cinema.rows() - halfFrontRows;
        int backSeats = backFrontRows * cinema.seatsPerRow();

        BigDecimal priceFront = HIGH_PRICE_PER_SEAT.multiply(BigDecimal.valueOf(frontSeats));
        BigDecimal priceBack = LOW_PRICE_PER_SEAT.multiply(BigDecimal.valueOf(backSeats));

        return priceFront.add(priceBack);
    }

    @Override
    public BigDecimal calculateCurrentIncome(CinemaTheater cinema) {
        return cinema.currentIncome();
    }

    @Override
    public BigDecimal calculateTicketPrice(SeatSelection seatSelection, CinemaTheater cinema) {
        int halfFrontRows = cinema.rows() / 2;
        if (seatSelection.row() <= halfFrontRows) {
            return HIGH_PRICE_PER_SEAT;
        }
        return LOW_PRICE_PER_SEAT;
    }
}
