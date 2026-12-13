package in.KgCoding.multithreding.runable;

public class printTask implements  Runnable{
    @Override
    public void run ( ) {
        //first task
        for ( int i = 0 ;i <=10 ;i++ ) {
            System.out.printf ( "%d %c " ,i,targetChar);
        }
        System.out.printf ("\n %s  %c  task complete: ",Thread.currentThread ().getName (),targetChar);
    }
    private final char targetChar;

    public printTask(char targetChar){
        this.targetChar=targetChar;
    }

}
