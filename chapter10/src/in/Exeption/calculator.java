package in.Exeption;

import java.util.Scanner;

public class calculator {
    public static void main ( String[] args ) {
        a ( );
    }

    private static void a ( ) {
        b ( );
    }

    private static void b ( ) {
        c ( );
    }

    private static void c ( ) {
        d ( );
    }

    private static void d ( ) {
        Scanner input = new Scanner ( System.in );
        System.out.print ( "enter first num:" );
        int first = input.nextInt ( );

        System.out.print ( "enter second num:" );
        int second = input.nextInt ( );
        try {
            int[] a = new int[ 5 ];
            int result = first / second;
            System.out.println ( result );
            a[ 5 ] = first / second;

        } catch ( ArithmeticException exception ) {
            System.out.printf ( "Divide by zero %s " ,exception.getMessage ( ) );
        } catch ( ArrayIndexOutOfBoundsException exception ) {
            System.out.println ( "Array is out of bound" );
        } catch ( Throwable th ) {
            System.out.println ( "Genrel exception" );
            throw th;
        }finally {
            System.out.println ("i am finally" );
        }
    }


}
