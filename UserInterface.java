package task;

class UserInterface implements EventListener {
    private EventManager eventManager;

    public UserInterface(EventManager eventManager) {
        this.eventManager = eventManager;

        this.eventManager.subscribe("користувач увійшов", this);
        this.eventManager.subscribe("користувач вийшов", this);
        this.eventManager.subscribe("помилка авторизації", this);
    }

    public void update(String eventType, String data) {
        if (eventType.equals("користувач увійшов")) {
            System.out.println("Ласкаво просимо)");
        } else if (eventType.equals("користувач вийшов")) {
            System.out.println("Щасливо!");
        } else if (eventType.equals("помилка авторизації")) {
            System.out.println("Помилка!!!");
        }
    }
}
