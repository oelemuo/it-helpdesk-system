public class Ticket {
    private int id;
    private String title;
    private String description;
    private Priority priority;
    private Status status;

    public Ticket(int id, String title, String description, Priority priority ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = Status.OPEN;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Priority getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setPriority (Priority priority) {
        this.priority = priority;
    }
}
