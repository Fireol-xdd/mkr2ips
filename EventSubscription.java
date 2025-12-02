package task;

public class EventSubscription {
    String eventType;
    EventListener listener;

    EventSubscription(String eventType, EventListener listener) {
        this.eventType = eventType;
        this.listener = listener;
    }
}

