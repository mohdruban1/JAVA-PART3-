import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class CountryMap {
     public static void main ( String[] args ) {
         Map<String ,String> countryMap = new HashMap<> ();
         countryMap.put ( "INDIA","DELHI" );
         countryMap.put ( "Bangladesh","Dhaka" );
         countryMap.put ( "Pakistan","islamabad" );

         System.out.print ("Enter country name:");
         Scanner input = new Scanner ( System.in );

         String country = input.next ();

         if ( countryMap.containsKey ( country ) )
             System.out.printf ( "capital of %s is %s  ",country,countryMap.get ( country ) );
           else
             System.out.println ("not found");
     }
}
