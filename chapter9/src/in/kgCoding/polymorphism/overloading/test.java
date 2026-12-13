package in.kgCoding.polymorphism.overloading;




public class test{
    public static void main ( String[] args ) {
    car c = new car ();
//    vehicle v = new vehicle ();
    plane p = new plane ();
    costTest ( c );
//    costTest ( v );
    costTest ( p );
//    vehicle vCar = new car ();

//    error
//    car cVeh = new vehicle ();

    }

    private static void costTest(vehicle veh){
//        through casting
//        car cVeh = (car ) veh;
//        cVeh.start ();
//        veh.start ();

//        through check
        if ( veh instanceof car){
            veh.start ();
        }
    }
}
