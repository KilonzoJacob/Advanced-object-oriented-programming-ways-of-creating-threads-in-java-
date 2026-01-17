public class RunnableExample implements Runnable {
    @Override
    public void run() {
        System.out.println("Running in a separate thread: " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        RunnableExample task = new RunnableExample();   
        Thread t = new Thread(task);                    
        t.start();                                      

        System.out.println("Back in main: " + Thread.currentThread().getName());
    }
}
