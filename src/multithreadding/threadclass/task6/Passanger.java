package multithreadding.threadclass.task6;

public class Passanger extends Thread{
    RailwayReservation reservation = null;
    String passangerName = null;

    public Passanger(RailwayReservation reservation, String passangerName) {
        this.reservation = reservation;
        this.passangerName = passangerName;
    }

    @Override
    public void run() {
        reservation.bookTicket(passangerName);
    }
}
