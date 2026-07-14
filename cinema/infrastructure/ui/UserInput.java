package cinema.infrastructure.ui;

public class UserInput {

    UserInterface ui;

    public UserInput(UserInterface ui) {
        this.ui = ui;
    }

    public int askOption() {
        return Integer.parseInt(ui.readLine());
    }

    public int askNumberOfSeatsPerRow() {
        ui.println("Enter the number of seats in each row:");
        return Integer.parseInt(ui.readLine());
    }

    public int askNumberOfRows() {
        ui.println("Enter the number of rows:");
        return Integer.parseInt(ui.readLine());
    }

    public int askRow() {
        ui.println("Enter a row number:");
        return Integer.parseInt(ui.readLine());
    }

    public int askSeat() {
        ui.println("Enter a seat number in that row:");
        return Integer.parseInt(ui.readLine());
    }
}
