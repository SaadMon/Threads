public class Main {
    public static void main(String args[]) throws InterruptedException {

        // *===> part1
        firstTHREAD t1 = new firstTHREAD();
        DemoRun demo = new DemoRun();
        Thread unThread = new Thread(demo);
        //t1.start();
        //unThread.start();

        // *===> part2
        CompteBancaire compte = new CompteBancaire();
        Runnable tache = () -> {
            for (int i = 0; i < 10; i++) {
                compte.deposer(1000);
            }
        };

        Thread t11 = new Thread(tache);
        Thread t22 = new Thread(tache);
        Thread t33 = new Thread(tache);

        t11.start();
        t22.start();
        t33.start();

        t11.join();
        t22.join();
        t33.join();

        //System.out.println("Solde final : " + compte.getSolde());

        // *===> part3
        Worker worker = new Worker();
        worker.start();

        Thread.sleep(3000);
        System.out.println("Main asks worker to interrupt...");
        worker.interrupt();
    }

    }
