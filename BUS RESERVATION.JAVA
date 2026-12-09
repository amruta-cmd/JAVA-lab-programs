class BusReservation {
    boolean seatAvailable = true;

   
    void bookSeatWithoutSync(String customer) {
        if (seatAvailable) {
            System.out.println(customer + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customer + " booked the seat successfully.");
        } else {
            System.out.println(customer + " failed. Seat already booked.");
        }
    }

   
    synchronized void bookSeatWithSync(String customer) {
        if (seatAvailable) {
            System.out.println(customer + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customer + " booked the seat successfully.");
        } else {
            System.out.println(customer + " failed. Seat already booked.");
        }
    }
}

public class BusReservationMain {
    public static void main(String[] args) {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Thread t1 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 1"));

        Thread t2 = new Thread(() ->
            bus1.bookSeatWithoutSync("Customer 2"));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Thread t3 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 1"));

        Thread t4 = new Thread(() ->
            bus2.bookSeatWithSync("Customer 2"));

        t3.start();
        t4.start();
    }
}
