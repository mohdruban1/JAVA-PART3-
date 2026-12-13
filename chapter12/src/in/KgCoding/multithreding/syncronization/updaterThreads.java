package in.KgCoding.multithreding.syncronization;

public class updaterThreads extends  Thread {
    private  final Counter counter;

    public updaterThreads(Counter counter){
        this.counter =counter;
    }

    @Override
    public void run ( ) {
        for ( int i = 0 ;i < 1000 ;i++ ) {
            counter.increment ();
        }
    }
}

