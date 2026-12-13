package in.kgCoding.abstraction1;

public class TestAbstraction{
    public static void main ( String[] args ) {
        Car car = new Car (7);
        car.commute ();
        System.out.println (car.getNoOfTier () );
        car.setNoOfTier (8);
        car.startsSound ();
        System.out.println (car.getNoOfTier () );
    }
}
