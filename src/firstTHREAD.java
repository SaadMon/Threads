import java.util.Date;

public class firstTHREAD extends Thread{
    private String txt;
    private int n;
    private Date dt;

    public void run(){

        while(isAlive()){
            dt= new Date();
            System.out.println("firstTHREAD : "+dt.getHours() +" "+dt.getMinutes()+" "+dt.getSeconds());
            try {
                Thread.sleep(1000);
            }catch (InterruptedException ex){
                break;
            }
        }



    }
}
