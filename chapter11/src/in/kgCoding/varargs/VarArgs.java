package in.kgCoding.varargs;

public class VarArgs {
    public static void main ( String[] args ) {
        System.out.println (sum(2,2,4,5,9));
    }
    public static int sum(int first,int second ,int... a ){
        int sum=first+second;
        for ( int i : a ) {
            sum+=i;
        }
        return sum;
    }
}
