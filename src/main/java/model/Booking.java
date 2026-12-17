package model;

import ticket.Ticket;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

public class Booking {

    private final String bookingId;
    private final Customer customer;
    private final Seat seat;
    private final Ticket ticket;
    private final LocalDateTime createdAt;

    public Booking(Customer customer, Seat seat, Ticket ticket) {
        this.bookingId = UUID.randomUUID().toString();
        this.customer = customer;
        this.seat = seat;
        this.ticket = ticket;
        this.createdAt = LocalDateTime.now();

    }

    public Customer getCustomer() {
        return customer;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Seat getSeat() {
        return seat;
    }

    public Ticket getTicket() {
        return ticket;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", customer=" + customer +
                ", seat=" + seat +
                ", ticket=" + ticket +
                ", createdAt=" + createdAt +
                '}';
    }
}
