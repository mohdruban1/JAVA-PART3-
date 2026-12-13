package in.KgCoding.multithreding.Sleep;

public class TestingSleep {
    public static void main ( String[] args ) throws InterruptedException {
        System.out.println ("Before sleep" );
        Thread.sleep ( 10000 );
        System.out.println ("Wakeup" );
    }
}
