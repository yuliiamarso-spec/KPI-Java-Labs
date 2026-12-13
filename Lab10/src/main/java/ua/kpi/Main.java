package ua.kpi;

import logging.LoggingConfig;
import model.*;
import controller.SkiPassController;
import view.ConsoleView;
import storage.JsonStorage;
import java.util.Collection;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) {

        LoggingConfig.configureLogger();

        Logger logger = LoggingConfig.getLogger();

        logger.info("Програму запущено");

        SkiPassRegistry registry = new SkiPassRegistry();

        JsonStorage storage = new JsonStorage("ski-passes.json");
        Collection<SkiPass> passes = storage.load();
        for (SkiPass pass : passes) {
            registry.register(pass);
        }

        Statistics statistics = new Statistics();

        SkiPassSystem system = new SkiPassSystem(registry);
        system.restoreNextId();

        Turnstile turnstile = new Turnstile(registry, statistics );

        SkiPassController controller = new SkiPassController(system, turnstile, statistics, registry);

        ConsoleView console = new ConsoleView(controller);

        console.run();

        storage.save(registry.getAllPasses());

        logger.info("Роботу програми завершено");

    }
}