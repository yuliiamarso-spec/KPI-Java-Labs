package logging;

import java.io.IOException;
import java.util.logging.*;

public class LoggingConfig {
    private static final Logger logger = Logger.getLogger("SkiPass");

    public static void configureLogger(){
        logger.setLevel(Level.INFO);
        logger.setUseParentHandlers(false);

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.WARNING);
        logger.addHandler(consoleHandler);

        try {
            FileHandler fileHandler = new FileHandler("logs/application.log", true);
            fileHandler.setLevel(Level.INFO);

            SimpleFormatter simpleFormatter = new SimpleFormatter();
            fileHandler.setFormatter(simpleFormatter);
            logger.addHandler(fileHandler);
        }
        catch (IOException ex){
            logger.severe(ex.getMessage());
        }
    }

    public static Logger getLogger(){
        return  logger;
    }
}
