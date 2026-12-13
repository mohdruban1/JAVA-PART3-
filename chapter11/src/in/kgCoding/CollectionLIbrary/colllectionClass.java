package in.kgCoding.CollectionLIbrary;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class colllectionClass {
    public static void main ( String[] args ) {
        List<Integer>  numList = new ArrayList<> ();
        numList.add ( 5 );
        numList.add ( 2 );
        numList.add ( 3 );
        Utility.print ( numList );
        Collections.sort ( numList );
        Utility.print ( numList );

//        List<Integer> unmodified  =  Collections.unmodifiableList ( numList )
    }
}
