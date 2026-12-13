package in.kgCoding104;

public class sleepTask implements  Runnable{

    @Override
    public void run ( ) {
        Thread current = Thread.currentThread ();
        System.out.printf ( " \n Started  with thread: %s",current.getName () );
        try {
            Thread.sleep (  getRandomNumber ()*1000);
        } catch ( InterruptedException e ) {
            throw new RuntimeException ( e );
        }
        System.out.printf ( " \n Ended with thread: %s",current.getName () );
    }
    private  int  getRandomNumber(){
        double random =Math.random ()*5+1;
        return (int) random;
    }
}
