package sav.application;

@FunctionalInterface
public interface Pacer {

    void pause(long millis);

    static Pacer none() {
        return millis -> { };
    }

    static Pacer threadSleep() {
        return millis -> {
            if (millis <= 0) {
                return;
            }
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };
    }
}