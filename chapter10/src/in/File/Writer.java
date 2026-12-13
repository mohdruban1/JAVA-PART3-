package in.File;

import java.io.FileWriter;
import java.io.IOException;

public class Writer {
    public static void main ( String[] args ) {
        String fileName = "java-course.txt";
       ;
        try( FileWriter writer = new FileWriter ( fileName ))
        {
            writer.write ( "this is a  java course" );
            for ( int i=0; i<=100; i++ )
                writer.write ( "*" );
            writer.write ( "-" );
            writer.flush ();
            System.out.println ("file writen succesfully" );
        }catch ( IOException exception ){
            System.out.printf ("Exception occured %s",exception.getMessage () );
        }
    }


}
