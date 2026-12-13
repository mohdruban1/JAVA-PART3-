package in.kgCoding105;

import java.util.concurrent.Callable;

public class factorialCalculator implements Callable<Integer> {

    private final  int number;

    public factorialCalculator ( int number ) {
        this.number = number;
    }

    @Override
    public Integer call ( ) throws Exception {
        if ( number<=1){
            Thread.sleep ( 2000 );
            return 1;
        }
        int result =1;
        for ( int i = 2 ;i <= number;i++ )
             result *= i;
        return result;
    }
}
