package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DayOfWeek;

public class WeekdaySkiPass extends SkiPass  {
    private final LocalTime startTime;
    private final LocalTime endTime;

    public WeekdaySkiPass(long id, LocalDate startDate, LocalDate endDate, int remainingRides, LocalTime startTime,
                          LocalTime endTime){
        super(id, SkiPassType.WEEKDAY, startDate, endDate, remainingRides);

        this.startTime = startTime;
        this.endTime = endTime;
    }

    @Override
    public boolean isValid() {
        if(isBlocked()){
            return false;
        }

        LocalDate date = LocalDate.now();
        DayOfWeek day = date.getDayOfWeek();
        LocalTime time = LocalTime.now();

        if (date.isBefore(getStartDate()) ||
                (getEndDate() != null && date.isAfter(getEndDate()))) {
            return false;
        }
        if(day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY){
            return false;
        }
        if (startTime != null && endTime != null &&
                (time.isBefore(startTime) || time.isAfter(endTime) || time.equals(endTime))) {
            return false;
        }
        if(getRemainingRides() == 0){
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" +
                "Time: " + (startTime == null || endTime == null
                ? "No time restriction"
                : startTime + " - " + endTime);
    }
}
