// LCK01-J: Do not synchronize on objects that may be reused
// Compliant Solution: doSomething() synchronizes using the intrinsic
//                     lock of the nonboxed Integer Lock

public class R09_LCK01_J {
    private int count = 0;
    private final Integer Lock = new Integer(count);

    public void doSomething(){
        synchronized (Lock){
            count++;
            // ...
        }
    } //end doSomething()
}
