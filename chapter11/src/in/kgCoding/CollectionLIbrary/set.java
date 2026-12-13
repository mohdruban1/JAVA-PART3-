package in.kgCoding.CollectionLIbrary;

import java.util.HashSet;
import java.util.Set;

public class set {
    public static void main ( String[] args ) {
        Set<String> names = new HashSet<> ();
        names.add ( "Ruban" );
        names.add ( "Mohd" );

        System.out.println (names.add ( "Mohd" ));
        Utility.print ( names );

    }
}
