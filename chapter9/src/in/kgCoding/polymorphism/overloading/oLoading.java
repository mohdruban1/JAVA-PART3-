package in.kgCoding.polymorphism.overloading;

public class oLoading{
    public  int sum (int a, int b){
        return a+b;
    }
    public  int sum (int a, int b,int c,int d){
        return a+b+c+d;
    }
    public  String sum (String a, String b,String c){
        return a+b+c;
    }

    oLoading(){
        System.out.println ("default constructer" );
    }

   oLoading (String p){
       System.out.println (p );
   }


    public static void main ( String[] args ) {
        oLoading ol = new oLoading ("y");
        System.out.println (ol.sum ( 23,4 ) );
        System.out.println (ol.sum ( 23,4,3,4 ) );
        System.out.println (ol.sum ( "K","G","C") );
        System.out.println (ol );
    }
}
