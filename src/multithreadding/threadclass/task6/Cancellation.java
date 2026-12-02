package multithreadding.threadclass.task6;

public class Cancellation extends Thread{
    RailwayReservation cancellation = null;

    public Cancellation(RailwayReservation cancellation) {
        this.cancellation = cancellation;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        cancellation.cancelTicket();
    }
}
