package mult;

class Hotel implements Runnable {
    final Object roomA = new Object();
    final Object roomB = new Object();
    private String guestName;

    Hotel(String guestName) {
        this.guestName = guestName;
    }

    public void run() {
        if (guestName.equals("Guest-1")) {
            synchronized (roomA) { // Guest-1 books roomA first
                System.out.println(guestName + " booked Room A");

                try { Thread.sleep(1000); } catch (InterruptedException e) {}

                synchronized (roomB) { // Then tries to book roomB
                    System.out.println(guestName + " booked Room B");
                }
            }
        } else {
            synchronized (roomB) { // Guest-2 books roomB first
                System.out.println(guestName + " booked Room B");

                try { Thread.sleep(1000); } catch (InterruptedException e) {}

                synchronized (roomA) { // Then tries to book roomA
                    System.out.println(guestName + " booked Room A");
                }
            }
        }
    }
}

public class HotelDeadlockSystem {
    public static void main(String[] args) {
        Hotel h1 = new Hotel("Guest-1");
        Hotel h2 = new Hotel("Guest-2");

        Thread t1 = new Thread(h1);
        Thread t2 = new Thread(h2);

        t1.start();
        t2.start();
    }
}
