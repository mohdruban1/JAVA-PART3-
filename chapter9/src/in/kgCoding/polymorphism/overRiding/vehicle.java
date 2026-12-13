package in.kgCoding.polymorphism.overRiding;

public class vehicle{

    private int noOfTier;

    vehicle(){
        this.noOfTier=0;
    }

     vehicle ( int noOfTier ) {
        this.noOfTier = noOfTier;
    }

    public int getNoOfTier ( ) {
        return this.noOfTier;
    }

    public  void start(){
        System.out.println ("Vehicle is Starting" );
    }

}
