package model;

public class Turnstile {
    private final SkiPassRegistry cardRegistry;
    private final Statistics statistics;

    public Turnstile(SkiPassRegistry cardRegistry, Statistics statistics){
        this.cardRegistry = cardRegistry;
        this.statistics = statistics;
    }

    public boolean checkAccess(long id){
        SkiPass pass = cardRegistry.findById(id);
        if (pass != null){
            if (pass.isValid()) {
                pass.decrementRides();

                statistics.recordAllowed(pass.getType());
                return true;
            }
            else{
                statistics.recordDenied(pass.getType());
            }
        }
        else{statistics.recordDenied(null);
        }
        return false;
    }
}
