import java.time.LocalDateTime;
public class Ticket {

    private String priority;
    private LocalDateTime createdAt;

    public Ticket(String priority, LocalDateTime createdAt) {
        this.priority = priority;
        this.createdAt = createdAt;
    }

    public String getPriority() {
        return priority;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return priority + " | " + createdAt;
    }
}