// VNA00-J: Ensure visibility when accessing shared primitive variables
// Compliant Solution: AtomicBoolean guarantees writes are visible to 
//                     other threads

import java.util.concurrent.atomic.AtomicBoolean;

public class R08_VNA00_J implements Runnable{
    private final AtomicBoolean done = new AtomicBoolean(false);
   
    @Override
    public void run(){
        while (!done.get()){
            try{
                // ...
                Thread.currentThread().sleep(1000); // Do something
            }
            catch (InterruptedException ie){
                Thread.currentThread().interrupt(); // Reset interrupted status
            }
        } //end while
    } //end run()

    public void shutdown(){
        done.set(true);
    } //end shutdown()
}
