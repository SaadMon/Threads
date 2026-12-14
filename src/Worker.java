// Worker.java
public class Worker extends Thread {
    @Override
    public void run() {
        while (!isInterrupted()) {
            System.out.println("Worker is running...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Interrupted while sleeping! Stopping cleanly.");
                break;
            }
        }
        System.out.println("Worker finished.");
    }
}