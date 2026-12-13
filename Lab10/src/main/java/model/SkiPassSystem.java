package model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.DayOfWeek;

public class SkiPassSystem {
    private long nextId = 10000;
    private final SkiPassRegistry registry;

    public SkiPassSystem(SkiPassRegistry registry){
        this.registry = registry;
    }

    public long generateId(){
        long id = nextId;
        nextId++;
        return id;
    }
    public SkiPass issueSeasonalPass(){
        long id = generateId();
        LocalDate startDate = LocalDate.of(2026, 12, 1);
        LocalDate endDate =  LocalDate.of(2027, 3, 31);

        SkiPass pass = new SeasonalSkiPass(id, startDate, endDate);
        registry.register(pass);
        return pass;
    }

    public SkiPass issueWeekdayPass(LocalDate startDate, SkiPassTariff tariff){
        long id = generateId();

        LocalDate endDate;

        if (tariff.getDays() == -1){
            endDate = null;
        }
        else {
            LocalDate currentDate = startDate;
            int count = 0;
            while(count < tariff.getDays()){
                if (currentDate.getDayOfWeek() != DayOfWeek.SATURDAY &&
                        currentDate.getDayOfWeek() != DayOfWeek.SUNDAY) {
                    count++;
                }
                if (count < tariff.getDays()) {
                    currentDate = currentDate.plusDays(1);
                }
            }

            endDate = currentDate;
        }

        int remainingRides = tariff.getRides();

        LocalTime startTime = tariff.getStartTime();

        LocalTime endTime = tariff.getEndTime();

        SkiPass pass = new WeekdaySkiPass(id, startDate, endDate, remainingRides,startTime, endTime);
        registry.register(pass);
        return pass;
    }

    public SkiPass issueWeekendPass(LocalDate startDate, SkiPassTariff tariff){
        long id = generateId();

        LocalDate endDate;

        if (tariff.getDays() == -1){
            endDate = null;
        }
        else {
            LocalDate currentDate = startDate;
            int count = 0;
            while(count < tariff.getDays()){
                if (currentDate.getDayOfWeek() == DayOfWeek.SATURDAY ||
                        currentDate.getDayOfWeek() == DayOfWeek.SUNDAY) {
                    count++;
                }
                if (count < tariff.getDays()) {
                    currentDate = currentDate.plusDays(1);
                }
            }

            endDate = currentDate;
        }

        int remainingRides = tariff.getRides();

        LocalTime startTime = tariff.getStartTime();

        LocalTime endTime = tariff.getEndTime();

        SkiPass pass = new WeekendSkiPass(id, startDate, endDate, remainingRides,startTime, endTime);
        registry.register(pass);
        return pass;
    }

    public boolean blockPass(long id) {
        SkiPass pass = registry.findById(id);

        if (pass != null) {
            pass.block();
            return true;
        }

        return false;
    }

    public void restoreNextId() {
        for (SkiPass pass : registry.getAllPasses()) {
            long lastId = pass.getId();
            if(lastId >= nextId){
                nextId = lastId + 1;
            }
        }
    }
}
