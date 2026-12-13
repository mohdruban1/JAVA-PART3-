package in.kgCoding.polymorphism.overRiding;


public class test{
    public static void main ( String[] args ) {
    car c = new car ();
    vehicle v = new vehicle ();
    plane p = new plane ();
    c.start ();
    p.start ();
    costTest ( c );
    costTest ( v );
    costTest ( p );

    }

    private static void costTest( vehicle veh){
        if ( veh instanceof car ){
            veh.start ();
        }
    }
}
