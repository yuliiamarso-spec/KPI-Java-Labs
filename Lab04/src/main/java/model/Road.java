package model;

import java.util.List;
import java.util.ArrayList;

public class Road {
    private final List<Vehicle<?>> carsInRoad;

    public Road() {
        carsInRoad = new ArrayList<>();
    }

    public boolean addCarToRoad(Vehicle<?> vehicle){
        if (!carsInRoad.contains(vehicle)) {
            carsInRoad.add(vehicle);
            return true;
        }
        return false;
    }

    public int getCountOfHumans(){
        int count = 0;
        for(Vehicle<?> vehicle : carsInRoad){
            count += vehicle.getOccupiedSeats();
        }
        return count;
    }
}
