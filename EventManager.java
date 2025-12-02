package task;

class EventManager {
    private static EventManager instance;
    private EventSubscription[] subscriptions;
    private int subscriptionCount;

    private EventManager() {
        subscriptions = new EventSubscription[100];
        subscriptionCount = 0;
    }

    public static EventManager getInstance() {
        if (instance == null) {
            instance = new EventManager();
        }
        return instance;
    }

    public void subscribe(String eventType, EventListener listener) {
        subscriptions[subscriptionCount] = new EventSubscription(eventType, listener);
        subscriptionCount++;
    }

    public void notify(String eventType) {
        for (int i = 0; i < subscriptionCount; i++) {
            
            if (subscriptions[i].eventType.equals(eventType)) {
                String data = "";
                subscriptions[i].listener.update(eventType, data);
            }
        }
    }
}