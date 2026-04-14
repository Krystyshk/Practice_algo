import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TicketQueue {
    private final BlockingQueue<SupportTicket> queue = new LinkedBlockingQueue<>();

    public void put(SupportTicket ticket) throws InterruptedException {
        queue.put(ticket);
    }

    public SupportTicket take() throws InterruptedException {
        return queue.take();
    }
}