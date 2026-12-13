package in.kgCoding.CollectionLIbrary;

import java.util.Collection;

public class Utility {
    public static <E>void print( Collection<E> collection ){
        System.out.print ("collection is :");
        for ( Object coll: collection )
            System.out.print (" "+coll);
    }
}
