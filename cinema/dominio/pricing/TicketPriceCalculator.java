package cinema.dominio.pricing;

import cinema.dominio.CinemaTheater;
import cinema.dominio.SeatSelection;

import java.math.BigDecimal;

public class TicketPriceCalculator {

    private final TicketPricingStrategyFactory ticketPricingStrategyFactory;

    public TicketPriceCalculator(TicketPricingStrategyFactory ticketPricingStrategyFactory) {
        this.ticketPricingStrategyFactory = ticketPricingStrategyFactory;
    }

    public BigDecimal calculateTotalIncome(CinemaTheater cinema) {
        CinemaPricingStrategy strategy = ticketPricingStrategyFactory.getStrategy(cinema);
        return strategy.calculateTotalIncome(cinema);
    }

    public BigDecimal calculateTicketPrice(CinemaTheater cinema, SeatSelection seatSelection) {
        CinemaPricingStrategy strategy = ticketPricingStrategyFactory.getStrategy(cinema);
        return strategy.calculateTicketPrice(seatSelection, cinema);
    }
}
