package in.kgCoding.CollectionLIbrary;

import java.util.ArrayList;
import java.util.List;

public class list {
    public static void main ( String[] args ) {
        List<String> strList =  new ArrayList<>();

        strList.add ( "Ruban" );
        strList.add ( 0,"Mohd" );
        if ( strList.contains ( "Ruban") )
            System.out.println (strList.indexOf ( "Ruban" ));
        for ( int i = 0 ;i < strList.size () ;i++ ) {
            System.out.println (strList.get ( i));
        }
        for ( String str: strList )
            System.out.println (str);
    }
}
