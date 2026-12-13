package model;

import java.time.LocalTime;

public enum SkiPassTariff {
    MORNING(1, -1, LocalTime.of(9, 0), LocalTime.of(13, 0)),
    AFTERNOON(1, -1, LocalTime.of(13, 0), LocalTime.of(17, 0)),
    ONE_DAY(1, -1, LocalTime.of(9, 0), LocalTime.of(17, 0)),
    TWO_DAYS(2, -1, LocalTime.of(9, 0), LocalTime.of(17, 0)),
    FIVE_DAYS(5, -1, LocalTime.of(9, 0), LocalTime.of(17, 0)),
    RIDES_10(-1, 10, null, null),
    RIDES_20(-1, 20, null, null),
    RIDES_50(-1, 50, null, null),
    RIDES_100(-1, 100, null, null);

    private final int days;
    private final int rides;
    private final LocalTime startTime;
    private final LocalTime endTime;

    private SkiPassTariff(int days, int rides, LocalTime startTime, LocalTime endTime){
        this.days = days;
        this.rides = rides;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    public int getDays(){
        return days;
    }
    public int getRides(){
        return rides;
    }
    public LocalTime getStartTime(){
        return startTime;
    }
    public LocalTime getEndTime(){
        return endTime;
    }

}