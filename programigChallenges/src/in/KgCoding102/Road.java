package in.KgCoding102;

public class Road {
    public static void main ( String[] args ) throws InterruptedException {
        TrafficLghtThread red = new TrafficLghtThread ( TrafficColor.RED );
        TrafficLghtThread yellow = new TrafficLghtThread ( TrafficColor.YELLOW );
        TrafficLghtThread green = new TrafficLghtThread ( TrafficColor.GREEN );

        green.start ();
        green.join ();
        yellow.start ();
        yellow.join ();
        red.start ();
    }
}
