package in.kgCoding.abstraction1;

public class Car extends Vehicle{
    @Override
    public void startsSound ( ) {
        System.out.println ("starts" );
    }

    private  int noOfDoors;

    public Car ( int noOfTier ) {
        super ( 4 );
    }

    @Override
    public void getSetGo ( ) {
        System.out.println ("going to transport" );
    }
}
