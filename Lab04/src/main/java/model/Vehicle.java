package model;

import java.util.List;
import java.util.ArrayList;


public abstract class Vehicle<T extends Human> {
    private final int maxSeats;
    private final List<T> passengers;

    public Vehicle(int maxSeats){
        this.maxSeats = maxSeats;
        passengers = new ArrayList<>();

    }

    public int getMaxSeats(){
        return maxSeats;
    }

    public int getOccupiedSeats(){
        return passengers.size();
    }

    public boolean addPassenger(T passenger) throws NoAvailableSeatsException{

        if (passengers.contains(passenger)) {
            return false;
        }

        if(passengers.size() >= maxSeats){
            throw new NoAvailableSeatsException("Вільні місця відсутні");
        }
        else{
            passengers.add(passenger);
            return true;

        }
    }

    public void removePassenger(T passenger) throws PassengerNotFoundException{
        if(passengers.contains(passenger) == false){
            throw new PassengerNotFoundException("Пасажир відсутній у транспортному засобі");
        }
        else{
            passengers.remove(passenger);
        }
    }

    public boolean containsPassenger(Human passenger) {
        return passengers.contains(passenger);
    }
}
