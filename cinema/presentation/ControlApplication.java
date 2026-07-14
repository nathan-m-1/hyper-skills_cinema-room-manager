package cinema.presentation;

public class ControlApplication {

    private boolean running = true;

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }
}
