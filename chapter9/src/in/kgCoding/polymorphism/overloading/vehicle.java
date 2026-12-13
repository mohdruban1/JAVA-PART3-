package in.kgCoding.polymorphism.overloading;

public abstract class vehicle{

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

    public abstract void start();

}
