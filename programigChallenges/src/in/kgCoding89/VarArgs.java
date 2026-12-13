package in.kgCoding89;

class VarArgs {
    public static void main ( String[] args ) {
        System.out.println (Concatenates ( "Mohd","Ruban" ));
    }
    public static String Concatenates(String ... strs ){
        StringBuilder sb = new StringBuilder ();
        for ( String str: strs )
            sb.append ( str ).append ( " " );
        return  sb.toString ();
    }
}
