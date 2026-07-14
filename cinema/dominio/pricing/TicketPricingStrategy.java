package cinema;

import java.math.BigDecimal;

public interface TicketPricingStrategy {

    boolean supports(int totalSeats);
    BigDecimal calculatePrice(int seatsPerRow, int totalRows);
}
