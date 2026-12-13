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

import model.SkiPass;
import model.WeekdaySkiPass;
import model.WeekendSkiPass;
import model.SeasonalSkiPass;

public class JsonStorage {
    private final Gson gson;
    private final String filePath;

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
            System.out.println("Error saving ski-passes!");
        }
    }

    public Collection<SkiPass> load() {
        try (FileReader reader = new FileReader(filePath)) {
            return gson.fromJson(reader,
                    new TypeToken<Collection<SkiPass>>() {}.getType());
        } catch (IOException e) {
            System.out.println("Error reading ski-passes!");
            return new ArrayList<>();
        }
    }
}