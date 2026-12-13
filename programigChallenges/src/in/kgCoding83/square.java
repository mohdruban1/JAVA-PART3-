package in.kgCoding83;

public class square extends  shape{
    private final  double sideInCm;

    public square ( double sideInCm ) {
        this.sideInCm = sideInCm;
    }

    public double getSideInCm ( ) {
        return sideInCm;
    }

    @Override
    public double calculateArea ( ) {
        return Math.pow ( sideInCm,2 );
    }
}
