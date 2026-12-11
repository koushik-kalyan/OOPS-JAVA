import java.util.concurrent.atomic.AtomicInteger;

class BusReservation {
    private final String[] seats;

    BusReservation(int totalSeats) {
        seats = new String[totalSeats];
    }

    boolean bookSeatUnsafe(int seatNo, String customer) {
        if (seats[seatNo] == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seats[seatNo] = customer;
            System.out.println(customer + " booked seat " + seatNo);
            return true;
        }
        System.out.println(customer + " found seat " + seatNo + " already booked");
        return false;
    }

    synchronized boolean bookSeatSafe(int seatNo, String customer) {
        if (seats[seatNo] == null) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seats[seatNo] = customer;
            System.out.println(customer + " booked seat " + seatNo);
            return true;
        }
        System.out.println(customer + " found seat " + seatNo + " already booked");
        return false;
    }

    String getOwner(int seatNo) {
        return seats[seatNo];
    }
}

class Customer extends Thread {
    private final BusReservation bus;
    private final int seatNo;
    private final boolean useSync;
    private final AtomicInteger successCount;

    Customer(String name, BusReservation bus, int seatNo, boolean useSync, AtomicInteger successCount) {
        super(name);
        this.bus = bus;
        this.seatNo = seatNo;
        this.useSync = useSync;
        this.successCount = successCount;
    }

    @Override
    public void run() {
        boolean booked = useSync
                ? bus.bookSeatSafe(seatNo, getName())
                : bus.bookSeatUnsafe(seatNo, getName());
        if (booked) {
            successCount.incrementAndGet();
        }
    }
}

public class Main {
    static void runSimulation(boolean useSync) throws InterruptedException {
        BusReservation bus = new BusReservation(10);
        AtomicInteger successCount = new AtomicInteger(0);
        int seatNo = 5;
        int customers = 5;
        Customer[] threads = new Customer[customers];

        for (int i = 0; i < customers; i++) {
            threads[i] = new Customer("Customer-" + (i + 1), bus, seatNo, useSync, successCount);
        }
        for (Customer c : threads) {
            c.start();
        }
        for (Customer c : threads) {
            c.join();
        }

        System.out.println("Successful bookings for seat " + seatNo + ": " + successCount.get());
        System.out.println("Final owner of seat " + seatNo + ": " + bus.getOwner(seatNo));
        if (successCount.get() > 1) {
            System.out.println("RACE CONDITION: seat was double booked");
        } else {
            System.out.println("No race condition: seat booked exactly once");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("===== WITHOUT SYNCHRONIZATION =====");
        runSimulation(false);

        System.out.println();
        System.out.println("===== WITH SYNCHRONIZATION =====");
        runSimulation(true);

        System.out.println();
        System.out.println("Koushik kalyan N");
        System.out.println("1WN25CS112");
    }
}
