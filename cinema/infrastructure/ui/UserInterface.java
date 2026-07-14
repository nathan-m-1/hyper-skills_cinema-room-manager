package cinema.infrastructure.ui;

public interface UserInterface {

    String readLine();

    void print(String message);

    void println(String message);

    void printf(String message, Object... args);
}
