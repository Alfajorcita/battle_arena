package utils;

public class CountDownService {

    public static void countDown() {
        CountDown countdown = new CountDown();
        Thread thread = new Thread(countdown, "Countdown Thread");
        thread.run();
    }
}

