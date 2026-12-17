package ticket;

public class StandardTicket implements Ticket {

    @Override
    public int getPrice() {
        return 500;
    }

    @Override
    public String getType() {
        return "Standard";
    }
}
