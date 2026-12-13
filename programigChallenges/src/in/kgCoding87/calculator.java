package in.kgCoding87;

import java.util.Scanner;

public class calculator {
    public static void main ( String[] args ) {
        Scanner inp = new Scanner ( System.in );

        System.out.print ("enter the first number :" );
        int first = inp.nextInt ();

        System.out.print ("enter the Second number :" );
        int second = inp.nextInt ();

        try {
            int result = first/second;
            System.out.println (result );
        }catch ( ArithmeticException   exception ){
            if ( exception.getMessage ().equals ( "/ by zero" ) )
                System.out.println ("divide by zero" );
            else
                throw exception;
        }
    }
}
