package Main;

public class CountDown implements Runnable{

    @Override
    public void run() {
        for (int i = 3; i >= 1; i--) {
            System.out.println(i);
            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {

                throw new RuntimeException(e);
            }
        }
        System.out.println("Battle starts now!");

    }
}

