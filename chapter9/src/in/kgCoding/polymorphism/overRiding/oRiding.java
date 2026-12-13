package in.kgCoding.polymorphism.overRiding;

public class oRiding{
    public  int sum (int a, int b){
        return a+b;
    }
    public  int sum (int a, int b,int c,int d){
        return a+b+c+d;
    }
    public  String sum (String a, String b,String c){
        return a+b+c;
    }

    oRiding (){
        System.out.println ("default constructor" );
    }

   oRiding ( String p){
       System.out.println (p );
   }


    public static void main ( String[] args ) {
        oRiding ol = new oRiding ("y");
        System.out.println (ol.sum ( 23,4 ) );
        System.out.println (ol.sum ( 23,4,3,4 ) );
        System.out.println (ol.sum ( "K","G","C") );
        System.out.println (ol );
    }
}
