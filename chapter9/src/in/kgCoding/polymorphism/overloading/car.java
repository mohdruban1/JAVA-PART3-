package in.kgCoding.polymorphism.overloading;

public class car extends vehicle{

    car(){
        super();
    }
car(int noOfTier){
    super(3);
}
    public  void start(){
        System.out.println ( super.getNoOfTier () );
        System.out.println ("starting the car" );
    }
}
