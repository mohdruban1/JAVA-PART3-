package in.kgCoding83;

public class Test{
    public static void main ( String[] args ) {
        circle circle = new circle ( 5 );
        square square = new square ( 10.3 );

        System.out.println (circle.getRadiosInCm () );
        System.out.println ( square.getSideInCm () );

        System.out.printf ( "Area is Circle%.2f\n" , circle.calculateArea ());
        System.out.printf ( "Area is Square%.2f",square.calculateArea () );
    }
}
