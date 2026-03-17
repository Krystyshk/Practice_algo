import java.util.Comparator;
import java.util.List;

/**
 * Сервіс для роботи з Ticket
 */
public class TicketService {

    /**
     * Сортування через anonymous class
     */
    public void sortAnonymous(List<Ticket> tickets) {
        tickets.sort(new Comparator<Ticket>() {
            @Override
            public int compare(Ticket o1, Ticket o2) {
                return o1.getPriority().compareTo(o2.getPriority());
            }
        });
    }

    /**
     * Сортування через lambda
     */
    public void sortLambda(List<Ticket> tickets) {
        tickets.sort((t1, t2) ->
                t1.getPriority().compareTo(t2.getPriority()));
    }

    /**
     * Method reference
     */
    public void sortMethodRef(List<Ticket> tickets) {
        tickets.sort(Comparator.comparing(Ticket::getPriority));
    }

    /**
     * Strategy
     */
    public void sortByStrategy(List<Ticket> tickets, String strategy) {

        Comparator<Ticket> comparator = switch (strategy) {

            case "priority" -> TicketComparators.BY_PRIORITY;

            case "createdAt" -> TicketComparators.BY_CREATED_AT;

            case "priorityThenCreatedAt" ->
                    TicketComparators.BY_PRIORITY_THEN_CREATED_AT;

            default -> throw new IllegalArgumentException("Невідома стратегія");
        };

        tickets.sort(comparator);
    }
}