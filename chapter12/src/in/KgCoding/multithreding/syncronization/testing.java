package in.KgCoding.multithreding.syncronization;

public class testing {
    public static void main ( String[] args ) throws InterruptedException {
        long startTime = System.currentTimeMillis ();
        Counter counter =new Counter ();
        updaterThreads t1 =  new updaterThreads ( counter );
        updaterThreads t2 = new updaterThreads ( counter );

        t1.start ();

        t1.join ();
        t2.start ();
        t2.join ();
//
//        try{ t1.start ();
//            t1.join ();
//            t2.start ();
//            t2.join ();
//        }catch ( InterruptedException e ){
//            System.out.println ("thread intrupted :" + e.getMessage () );
//        }
        long endTime = System.currentTimeMillis ();
        System.out.printf ("final counter value=%d,and time  %d",counter.getCount () ,endTime-startTime);
    }
    }
