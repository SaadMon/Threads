public class Main {
    public static void main(String args[]) {
        firstTHREAD t1 = new firstTHREAD();
        DemoRun demo = new DemoRun();
        Thread unThread = new Thread(demo);
        t1.start();
        //unThread.start();

    }
}