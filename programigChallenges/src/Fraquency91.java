import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

class Fraquency {
     public static void main ( String[] args ) {
         List<Integer> list = Arrays.asList ( 1,2,4,2,5,1,6,2 );
         System.out.println ( Collections.frequency ( list,2 ) );
     }
}
