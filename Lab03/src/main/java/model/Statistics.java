package model;

import java.util.HashMap;
import java.util.Map;

public class Statistics {
    private int allowedCount;
    private int deniedCount;

    private final Map<SkiPassType, Integer> allowedByType = new HashMap<>();
    private final Map<SkiPassType, Integer> deniedByType = new HashMap<>();

    public void recordAllowed(SkiPassType type) {
        allowedCount++;
        allowedByType.put(type, allowedByType.getOrDefault(type, 0) + 1);
    }

    public void recordDenied(SkiPassType type) {
        deniedCount++;
        if (type != null){
            deniedByType.put(type, deniedByType.getOrDefault(type, 0) + 1);
        }
    }

    public int getAllowedCount(){
        return allowedCount;
    }
    public int getDeniedCount(){
        return deniedCount;
    }
    public int getAllowedByType(SkiPassType type){
        return allowedByType.getOrDefault(type, 0);
    }
    public int getDeniedByType(SkiPassType type){
        return deniedByType.getOrDefault(type, 0);
    }
}


