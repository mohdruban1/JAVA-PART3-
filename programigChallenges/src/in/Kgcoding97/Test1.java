package in.Kgcoding97;


public class Test1 {
    public static void main ( String[] args ) {
        for ( Day value : Day.values () ) {
            System.out.printf ( "%s : %s\n" ,value ,value.getType () );
        }
    }
}
