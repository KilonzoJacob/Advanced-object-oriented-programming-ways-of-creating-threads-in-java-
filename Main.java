class MyThread extends Thread {
    public void run() {
        System.out.println("I am a software developer");
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();
    }
}
