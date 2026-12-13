package in.KgCoding.multithreding.ThreeadClass;

public class ThirdTask extends Thread{

    @Override
    public void run ( ) {

        //third task
        for ( int i = 0 ;i <=1000 ;i++ ) {
            System.out.printf ( "%d# " ,i);
        }
        System.out.printf ("\n %s  # task copmlete",Thread.currentThread ());
    }
}
