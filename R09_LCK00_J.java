// LCK01-J: Do not synchronize on objects that may be reused

public class R09_LCK00_J {
    private final Boolean initialized = Boolean.FALSE;

    public void doSomething(){
        synchronized (initialized){
            // ...
        }
    }
}
