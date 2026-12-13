package in.kgCoding83;

public class circle extends shape{
    private final double radiosInCm;

    public circle ( double radiosInCm ) {
        this.radiosInCm = radiosInCm;
    }

    public double getRadiosInCm ( ) {
        return radiosInCm;
    }

    @Override
    public double calculateArea ( ) {
        return Math.PI *Math.pow ( radiosInCm,2 );
    }
}
