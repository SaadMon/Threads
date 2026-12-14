import java.util.Date;

public class DemoRun implements Runnable{
    private Date dt;
    public void run(){
        while(true){
            dt= new Date();
            System.out.println("DemoRun : "+dt.getHours() +" "+dt.getMinutes()+" "+dt.getSeconds());
            try {
                Thread.sleep(1000);
            }catch (InterruptedException ex){
                break;
            }
        }
    }
}
