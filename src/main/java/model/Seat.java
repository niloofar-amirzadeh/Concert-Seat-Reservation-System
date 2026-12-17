package model;

public class Seat {

    private final int seatNumber;
    private final SeatStatus status;

    public Seat(int seatNumber, SeatStatus status) {
        this.seatNumber = seatNumber;
        this.status = status;
    }
    public int getSeatNumber() {
        return seatNumber;
    }
    public SeatStatus getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return status == SeatStatus.Available;
    }


    @Override
    public String toString() {
        return "Seat{" + "seatNumber=" + seatNumber + ", status=" + status + '}';
    }
}
