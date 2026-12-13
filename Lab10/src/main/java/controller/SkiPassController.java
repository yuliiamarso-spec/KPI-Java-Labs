package controller;

import logging.LoggingConfig;
import model.SkiPassSystem;
import model.Turnstile;
import model.Statistics;
import model.SkiPassRegistry;
import model.SkiPass;
import model.SkiPassTariff;
import model.SkiPassType;
import java.time.LocalDate;
import java.util.Collection;
import java.util.logging.Logger;

public class SkiPassController {
    private final SkiPassSystem system;
    private final Turnstile turnstile;
    private final Statistics statistics;
    private final SkiPassRegistry registry;
    private static final Logger logger = LoggingConfig.getLogger();

    public SkiPassController(SkiPassSystem system, Turnstile turnstile, Statistics statistics, SkiPassRegistry registry){
        this.system = system;
        this.turnstile = turnstile;
        this.statistics = statistics;
        this.registry = registry;
    }

    public SkiPass issueWeekdayPass(LocalDate startDate, SkiPassTariff tariff){
        SkiPass weekdayPass = system.issueWeekdayPass(startDate, tariff);
        logger.info("Абонемент буднього дня створено");
        return weekdayPass;
    }

    public SkiPass issueWeekendPass(LocalDate startDate, SkiPassTariff tariff){
        SkiPass weekendPass = system.issueWeekendPass(startDate, tariff);
        logger.info("Абонемент вихідного дня створено");
        return weekendPass;
    }
    public SkiPass issueSeasonalPass(){
        SkiPass seasonalPass = system.issueSeasonalPass();
        logger.info("Сезонний абонемент створено");
        return seasonalPass;
    }

    public boolean blockPass(long id) {
        boolean result = system.blockPass(id);
        logger.info("Виконано запит на блокування абонемента. ID: " + id);
        return result;
    }

    public boolean checkAccess(long id){
        boolean access = turnstile.checkAccess(id);
        if (access){
            logger.info("Доступ дозволено. ID: " + id);
        }else{
            logger.warning("Доступ заборонено. ID: " + id);
        }
        return access;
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
    public  Collection<SkiPass> getAllPasses(){return registry.getAllPasses();}
}
