import java.util.Comparator;
public class TicketComparators {

    // сортування за пріоритетом
    public static final Comparator<Ticket> BY_PRIORITY =
            Comparator.comparing(Ticket::getPriority);

    // сортування за датою
    public static final Comparator<Ticket> BY_CREATED_AT =
            Comparator.comparing(Ticket::getCreatedAt);

    // комбінований компаратор
    public static final Comparator<Ticket> BY_PRIORITY_THEN_CREATED_AT =
            BY_PRIORITY.thenComparing(BY_CREATED_AT);

    public static class PriorityComparator implements Comparator<Ticket> {
        @Override
        public int compare(Ticket o1, Ticket o2) {
            return o1.getPriority().compareTo(o2.getPriority());
        }
    }
}
