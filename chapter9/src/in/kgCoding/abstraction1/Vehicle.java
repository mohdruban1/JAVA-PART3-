package in.kgCoding.abstraction1;

public abstract class Vehicle implements  Transport{
    private int noOfTier;

    public Vehicle ( int noOfTier ) {
        this.noOfTier = noOfTier;
    }

    public int getNoOfTier ( ) {
        return noOfTier;
    }
    public abstract   void startsSound ();
    public void setNoOfTier ( int noOfTier ) {
        this.noOfTier = noOfTier;
//        return false;
    }
    public void commute(){
        System.out.println ("Going" );
    }
}
