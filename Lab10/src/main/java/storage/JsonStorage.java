package storage;

import java.util.Collection;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.time.LocalDate;
import java.time.LocalTime;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonPrimitive;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.logging.Logger;

import logging.LoggingConfig;
import model.SkiPass;
import model.WeekdaySkiPass;
import model.WeekendSkiPass;
import model.SeasonalSkiPass;

public class JsonStorage {
    private final Gson gson;
    private final String filePath;
    private static final Logger logger = LoggingConfig.getLogger();

    public JsonStorage(String filePath){
        this.gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class,
                        (JsonSerializer<LocalDate>) (src, type, context) ->
                                new JsonPrimitive(src.toString()))
                .registerTypeAdapter(LocalDate.class,
                        (JsonDeserializer<LocalDate>) (json, type, context) ->
                                LocalDate.parse(json.getAsString()))
                .registerTypeAdapter(LocalTime.class,
                        (JsonSerializer<LocalTime>) (src, type, context) ->
                                new JsonPrimitive(src.toString()))
                .registerTypeAdapter(LocalTime.class,
                        (JsonDeserializer<LocalTime>) (json, type, context) ->
                                LocalTime.parse(json.getAsString()))
                .registerTypeAdapter(SkiPass.class,
                        (JsonDeserializer<SkiPass>) (json, type, context) -> {
                            String passType = json.getAsJsonObject()
                                    .get("type").getAsString();

                            return switch (passType) {
                                case "WEEKDAY" -> context.deserialize(json, WeekdaySkiPass.class);
                                case "WEEKEND" -> context.deserialize(json, WeekendSkiPass.class);
                                case "SEASONAL" -> context.deserialize(json, SeasonalSkiPass.class);
                                default -> throw new IllegalArgumentException("Unknown ski-pass type");
                            };
                        })
                .create();
        this.filePath = filePath;
    }

    public void save(Collection<SkiPass> passes) {
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(passes, writer);
        } catch (IOException e) {
            logger.severe("Помилка збереження абонементів: " + e.getMessage());
            return;
        }
        logger.info("Абонементи успішно збережено");
    }

    public Collection<SkiPass> load() {
        try (FileReader reader = new FileReader(filePath)) {
            Collection<SkiPass> passes = gson.fromJson(reader,
                    new TypeToken<Collection<SkiPass>>() {}.getType());
            if (passes == null){
                passes = new ArrayList<>();
                logger.warning("Файл не містить даних. Створено порожню колекцію");
            }else {
                logger.info("Абонементи успішно завантажено. Кількість: " + passes.size());
            }
            return passes;
        } catch (IOException e) {
            logger.severe("Помилка завантаження абонементів: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}