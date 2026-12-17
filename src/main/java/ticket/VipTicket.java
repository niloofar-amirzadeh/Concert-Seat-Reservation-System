package ticket;

public class VipTicket implements Ticket {

    @Override
    public int getPrice() {
        return 1000;
    }

    @Override
    public String getType() {
        return "VIP";
    }
}
