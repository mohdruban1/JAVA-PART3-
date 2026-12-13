package in.Kgcoding97;

public enum Day {
    MONDAY(true),
    TUESDAY(true),
    WEDNESDAY(true),
    THURSDAY(true),
    FRIDAY(true),
    SATURDAY(false),
    SUNNDAY(false);

    private final  boolean isWeekday;

    Day ( boolean isWeekday ) {
        this.isWeekday = isWeekday;
    }

    public String getType(){
        return isWeekday ? "Weekday": "Weekend";
    }
}
