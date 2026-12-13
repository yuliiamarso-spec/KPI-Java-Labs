package controller;

import model.SkiPassSystem;
import model.Turnstile;
import model.Statistics;
import model.SkiPassRegistry;
import model.SkiPass;
import model.SkiPassTariff;
import model.SkiPassType;
import java.time.LocalDate;
import java.util.Collection;

public class SkiPassController {
    private final SkiPassSystem system;
    private final Turnstile turnstile;
    private final Statistics statistics;
    private final SkiPassRegistry registry;

    public SkiPassController(SkiPassSystem system, Turnstile turnstile, Statistics statistics, SkiPassRegistry registry){
        this.system = system;
        this.turnstile = turnstile;
        this.statistics = statistics;
        this.registry = registry;
    }

    public SkiPass issueWeekdayPass(LocalDate startDate, SkiPassTariff tariff){
        return system.issueWeekdayPass(startDate, tariff);
   }
    public SkiPass issueWeekendPass(LocalDate startDate, SkiPassTariff tariff){
        return system.issueWeekendPass(startDate, tariff);

    }
    public SkiPass issueSeasonalPass(){
        return system.issueSeasonalPass();
    }

    public boolean blockPass(long id) {
        return system.blockPass(id);
    }
    public boolean checkAccess(long id){
        return turnstile.checkAccess(id);
    }
    public int getAllowedCount(){return statistics.getAllowedCount();}
    public int  getDeniedCount(){
        return statistics.getDeniedCount();
    }
    public int getAllowedByType(SkiPassType type){
        return statistics.getAllowedByType(type);
    }
    public int getDeniedByType(SkiPassType type){
        return statistics.getDeniedByType(type);
    }
    public  Collection<SkiPass> getAllPasses(){return registry.getAllPasses();
    }
}
