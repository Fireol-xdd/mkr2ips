package task;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація системи менеджера подій ===\n");

        EventManager eventManager = EventManager.getInstance();

        AuthenModule authModule = new AuthenModule(eventManager);
        LogModule logModule = new LogModule(eventManager);
        UserInterface userInterface = new UserInterface(eventManager);

        System.out.println("Вхід користувача");
        authModule.login("Тарас");

        System.out.println("\nВихід користувача");
        authModule.logout("Тарас");

        System.out.println("\nПомилка доступу");
        eventManager.notify("помилка авторизації");

        System.out.println("\nПеревірка");
        EventManager anotherManager = EventManager.getInstance();
        System.out.println("EventManager є тим самим екземпляром: " + (eventManager == anotherManager));
    }
}
