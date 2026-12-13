package model;

import java.time.LocalDate;

public abstract class SkiPass {
    private final long id;
    private final SkiPassType type;
    private final LocalDate startDate;
    private final LocalDate endDate;
    private int remainingRides;
    private boolean blocked = false;

    protected SkiPass (long id, SkiPassType type, LocalDate startDate, LocalDate endDate, int remainingRides){
        this.id = id;
        this.type = type;
        this.startDate = startDate;
        this.endDate = endDate;
        this.remainingRides = remainingRides;
    }

    public long getId(){

        return id;
    }
    public SkiPassType getType(){

        return type;
    }
    public LocalDate getStartDate(){
        return startDate;
    }
    public LocalDate getEndDate(){
        return endDate;
    }
    public int getRemainingRides(){
        return remainingRides;
    }
    public boolean isBlocked(){

        return blocked;
    }
    public void block(){

        blocked = true;
    }
    public abstract boolean isValid();

    void decrementRides(){
        if (remainingRides >= 1) {
            remainingRides--;
        }
    }

    @Override
    public String toString(){
        return "Ski-pass ID: " + id + "\n" +
                "Ski-pass type: " + type + "\n" +
                "Start Date: " + startDate + "\n" +
                "End Date: " + (endDate == null ? "No expiration" : endDate) + "\n" +
                "Remaining Rides: " + (remainingRides == -1 ? "Unlimited" : remainingRides) + "\n" +
                "Blocked: " + blocked;
    }

}