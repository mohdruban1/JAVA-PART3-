package in.KgCoding.multithreding.Executor;

public class printTask implements  Runnable{
    @Override
    public void run ( ) {
        //first task
        for ( int i = 0 ;i <=100 ;i++ ) {
            try {
                Thread.sleep ( 50 );
            } catch ( InterruptedException e ) {
                throw new RuntimeException ( e );
            }
            System.out.printf ( "%d %c " ,i,targetChar);
        }
        System.out.printf ("\n %s  %c  task complete \n",Thread.currentThread ().getName (),targetChar);
    }
    private final char targetChar;

    public printTask ( char targetChar){
        this.targetChar=targetChar;
    }

}
