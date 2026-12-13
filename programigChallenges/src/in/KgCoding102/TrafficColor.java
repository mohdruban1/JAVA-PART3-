package in.KgCoding102;

public enum TrafficColor {
    RED(9000),
    YELLOW(1000),
    GREEN(3000);

    private int onTimeInMillis;

    public int getOnTimeInMillis ( ) {
        return onTimeInMillis;
    }

    TrafficColor ( int onTimeInMillis ) {
        this.onTimeInMillis = onTimeInMillis;
    }

}
