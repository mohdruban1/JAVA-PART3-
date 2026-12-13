import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

class uniqueCharecter {
    public static void main ( String[] args ) {
        Set<Character> unique = new HashSet<> ();
        Scanner input =  new Scanner ( System.in );

        System.out.print ("pls enter the string:");
        String userStr= input.next ();

        for ( char ch : userStr.toCharArray())
            unique.add ( ch );

        System.out.printf ("your String has %d unique charecter:\n",unique.size ());
    }
}
