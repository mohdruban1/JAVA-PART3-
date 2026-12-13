package in.kgCoding.CollectionLIbrary;

public enum enums {
    RED("Stop"),GREEN("Go"),YELLOW("ready");

    private final String action;

    enums ( String action ) {
        this.action = action;
    }

    public static void main ( String[] args ) {
        enums color =  enums.GREEN;
        System.out.println (color.action);
        System.out.println (color);

//        or
        enums color1 =  enums.valueOf ( "RED" );
        System.out.println (color1);
        System.out.println (color1.action);

    }

}
