package multithreadding.threadclass.task6;

public class RailwayApp {

    public static void main(String[] args) {
        RailwayReservation railway = new RailwayReservation();

        Passanger p1 = new Passanger(railway, "Henil");

        Cancellation c1 = new Cancellation(railway);

        p1.start();
        c1.start();
    }
}
