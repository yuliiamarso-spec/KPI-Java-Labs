package ua.kpi;

import model.*;
import controller.SkiPassController;
import view.ConsoleView;
import storage.JsonStorage;
import java.util.Collection;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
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
    }
}