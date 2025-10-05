// TPS00-J: Use thread pools to enable graceful degradation of service
//          during traffic bursts
// Compliant Solution: Use fixed thread pool to limit number of concurrent
//                     threads.

// class Helper remains unchanged
class Helper{
    public void handle(Socket socket){
        // ...
    }
}

final class RequestHandler{
    private final Helper helper = new Helper();
    private final ServerSocket server;
    private final ExecutorService exec;

    private RequestHandler(int port, int poolSize) throws IOException{
        server = new ServerSocket(port);
        exec = Executors.newFixedThreadPool(poolSize);
    } //end constructor

    public static RequestHandler newInstance(int poolSize) 
            throws IOException{
        return new RequestHandler(0, poolSize); // Selects next available port
    } //end newInstance()

    public void handleRequest(){
        Future <?> future = exec.submit(new Runnable() {
            @Override
            public void run() {
                try {
                    helper.handle(server.accept());
                }
                catch (IOException e){
                    // Forward to handler
                }
            } //end run()
        });
    } //end handleRequest()

    // ... Other methods such as shutting down the thread pool
    // and task cancellation ...
}