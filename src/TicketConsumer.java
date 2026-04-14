import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TicketConsumer implements Runnable {
    private final TicketQueue queue;
    private final ConcurrentHashMap<String, Integer> stats;

    public TicketConsumer(TicketQueue queue, ConcurrentHashMap<String, Integer> stats) {
        this.queue = queue;
        this.stats = stats;
    }

    @Override
    public void run() {
        try {
            while (true) {
                SupportTicket ticket = queue.take();

                if (ticket.equals(SupportTicket.POISON_PILL)) {
                    System.out.println("[" + Thread.currentThread().getName() + "] Завершение consumer");
                    break;
                }

                stats.merge(ticket.topic(), 1, Integer::sum);
                System.out.println("[" + Thread.currentThread().getName() + "] Обработана заявка: " + ticket);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}