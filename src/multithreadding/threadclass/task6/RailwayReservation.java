package multithreadding.threadclass.task6;

public class RailwayReservation {
    int availableSeats = 0;

    public void bookTicket(String passangearName) {
        System.out.println(passangearName + " is checking seat availability.");

        while (availableSeats == 0) {
            System.out.println(passangearName + " is waiting for seat...");

            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Thread interrpted");
                return;
            }
        }
        availableSeats--;

        System.out.println(passangearName + " has successfully booked tickets.");

        System.out.println("Remaining seats : " + availableSeats);
    }

    // cancel ticket function
    public void cancelTicket() {
        System.out.println("Ticket cancel requested....!!");

        availableSeats++;

        System.out.println("Ticket canceled successfully.");

        System.out.println("Total available ticket = " + availableSeats);

        // Notify waiting passenger
        notify();
    }
}
