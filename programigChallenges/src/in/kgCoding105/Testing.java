package in.kgCoding105;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Testing {
    public static void main ( String[] args ) throws ExecutionException, InterruptedException {
        try (ExecutorService service = Executors.newFixedThreadPool ( 3 )) {
            List<Future<Integer>> list = new ArrayList<> ( );
            for ( int i = 0 ;i < 10 ;i++ ) {
                factorialCalculator task = new factorialCalculator ( i );
                list.add ( service.submit ( task ) );
            }
            for ( Future<Integer> Future : list ) {
                System.out.printf ( " \n result is : %d" ,Future.get ( ) );
                if ( !service.awaitTermination ( 1 ,TimeUnit.SECONDS ) )
                    service.shutdownNow ( );
            }
            service.shutdown();
        }
    }
}
