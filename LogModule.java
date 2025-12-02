package task;

public class LogModule implements  EventListener {
    private EventManager eventManager;
    private String[] logs ;
    private int logCount = 0;

    public LogModule(EventManager eventManager) {
        this.eventManager = eventManager;
        this.logs = new String[100];
        this.logCount = 0;

        this.eventManager.subscribe("користувач увійшов", this);
        this.eventManager.subscribe("користувач вийшов", this);
        this.eventManager.subscribe("помилка авторизації", this);
    }
    @Override
    public void update(String eventType, String data) {
        String logEntry = "logModule (демонстрація логів) :" + eventType + " - " + data;
        logs[logCount] = logEntry;
        logCount++;
        System.out.println(logEntry);
    }
    public void showLog(String logEntry) {
        System.out.println(logEntry);

    }
}
