/*  Q7. Ticket Booking System Using Multithreading.

Create a TicketBooking class containing a limited number of available seats.

Create multiple threads representing different users attempting to book tickets simultaneously.

Use synchronization to ensure that two users cannot book the same available seat.

Display successful and unsuccessful booking attempts.*/

class TicketBooking {

    int seats = 3;

    synchronized void bookTicket(String name) {

        if (seats > 0) {

            System.out.println(name + " booked a ticket.");

            seats--;

            System.out.println("Remaining seats: " + seats);

        } else {

            System.out.println(name + " booking failed. No seats available.");
        }
    }
}

class User extends Thread {

    TicketBooking booking;

    User(TicketBooking booking, String name) {

        this.booking = booking;
        this.setName(name);
    }

    public void run() {

        booking.bookTicket(getName());
    }
}

class MainClass {

    public static void main(String[] args) {

        TicketBooking b = new TicketBooking();

        User u1 = new User(b, "User 1");
        User u2 = new User(b, "User 2");
        User u3 = new User(b, "User 3");
        User u4 = new User(b, "User 4");
        User u5 = new User(b, "User 5");

        u1.start();
        u2.start();
        u3.start();
        u4.start();
        u5.start();
    }
}