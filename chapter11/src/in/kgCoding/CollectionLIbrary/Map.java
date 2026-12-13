package in.kgCoding.CollectionLIbrary;


import java.util.HashMap;

public class Map {
    public static void main ( String[] args ) {
        java.util.Map<String ,Integer> map = new HashMap<> ();

        map.put ( "Ruban",30 );
        map.put ( "rr",45 );

        System.out.println (map.size ());
        System.out.println (map.get ( "Ruban" ));
        for ( String s : map.keySet () ) {
            System.out.printf ("%s : %S\n",s,map.get(s));
        }
        System.out.println (map.containsKey ( "rr" ));
        System.out.println (map.containsKey ( "r" ));
        System.out.println (map.remove ( "rr" ));
        System.out.println (map.size());

    }
}
