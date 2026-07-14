package cinema.dominio;

import java.math.BigDecimal;

public class CinemaTheater {

    private static final int SMALL_CINEMA_MAX_SEATS = 60;

    private final int rows;
    private final int seatsPerRow;
    private final boolean[][] seats;
    private int purchasedTickets = 0;
    private BigDecimal currentIncome = BigDecimal.ZERO;

    public CinemaTheater(int rows, int seatsPerRow) {
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        this.seats = new boolean[rows][seatsPerRow];
    }

    public int capacity() {
        return rows * seatsPerRow;
    }

    public boolean isLarge(){
        return capacity() > SMALL_CINEMA_MAX_SEATS;
    }

    public void reserveSeat(SeatSelection seatSelection, BigDecimal ticketPrice) {
        seats[seatSelection.row() - 1][seatSelection.seat() -1] = true;
        currentIncome = currentIncome.add(ticketPrice);
        purchasedTickets++;
    }

    public int rows(){
        return rows;
    }

    public int seatsPerRow(){
        return seatsPerRow;
    }

    public int purchasedTickets(){
        return purchasedTickets;
    }

    public float occupiedSeatPercentage(){
        float totalSeats = rows * seatsPerRow;
        return purchasedTickets * 100f / totalSeats;
    }

    public boolean isReservedSeat(int row, int seat) {
        return seats[row - 1][seat - 1];
    }

    public boolean isValidSeat(int row, int seat) {
        return row > 0 && row < rows && seat > 0 && seat < seatsPerRow;
    }

    public BigDecimal currentIncome(){
        return currentIncome;
    }
}

