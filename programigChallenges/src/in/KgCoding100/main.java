package in.KgCoding100;

public class main {
    public static void main ( String[] args ) throws InterruptedException {
        ThreadsState t1 = new ThreadsState ( );
        System.out.printf ( "Create the thread :%s\n" ,t1.getState ( ) );

        t1.start ( );
        t1.join ( );

        System.out.printf ( "thread  finish :%s\n" ,t1.getState ( ) );

    }
}
