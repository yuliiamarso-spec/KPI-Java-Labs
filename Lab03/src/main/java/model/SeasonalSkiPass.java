package model;

import java.time.LocalDate;

public class SeasonalSkiPass extends SkiPass {

    public SeasonalSkiPass(long id, LocalDate startDate, LocalDate endDate){
        super(id, SkiPassType.SEASONAL, startDate, endDate, -1);
    }

    @Override
    public boolean isValid() {
        if (isBlocked()){
            return false;
        }

        LocalDate date = LocalDate.now();

        if(date.isBefore(getStartDate()) || date.isAfter(getEndDate())){
            return false;
        }
        return true;
    }
}
