package task;

class AuthenModule implements EventListener {
    private EventManager eventManager;
    public AuthenModule(EventManager eventManager) {
    this.eventManager = eventManager;
    this.eventManager.subscribe("користувач зайшов",this );
    this.eventManager.subscribe("користувач вийшов",this );
    }

    @Override
    public void update(String eventType, String data) {
    if (eventType.equals("користувач зайшов")){
        System.out.println("Модуль увтентифікаці: користувач увійшов - " + data );
    }
    else if (eventType.equals("користувач вийшов ")){
        System.out.println("Модуль увтентифікаці: користувач вийшов - " +data    );
    }
    }
    public void login(String username) {
        System.out.println("Модуль увтентифікаці : виконується вхід...");
        eventManager.notify("користувач зайшов");
    }
    public void logout(String username) {
         System.out.println("Модуль увтентифікаці : виконується вихід...");
        eventManager.notify("користувач вийшов");
    }
}
