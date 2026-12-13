package ua.kpi.task3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HtmlTagCounter {
    private final String url;

    public HtmlTagCounter(String url) {
        this.url = url;
    }

    private String getHtmlContent(){

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(URI.create(url).toURL().openStream(),
                        StandardCharsets.UTF_8))) {
            String line;
            StringBuilder htmlContent = new StringBuilder();

            while ((line = reader.readLine()) != null) {
                htmlContent.append(line).append('\n');
            }

            return htmlContent.toString();
        }

        catch (IOException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public Map<String, Integer> countTags(){
        String htmlContent = getHtmlContent();

        if (htmlContent == null){
            return null;
        }

        Pattern pattern = Pattern.compile("<([a-zA-Z][a-zA-Z0-9-]*)\\b");
        Matcher matcher = pattern.matcher(htmlContent);

        HashMap<String, Integer> tagCounts = new HashMap<String, Integer>();

        while (matcher.find()){
            String tag = matcher.group(1);
            tagCounts.put(tag, (tagCounts.getOrDefault(tag,0) + 1));
        }
        return tagCounts;
    }

    public Map<String, Integer> sortByName(Map<String, Integer> tagCounts){
        TreeMap<String, Integer> byName = new TreeMap<>(tagCounts);
        return byName;
    }

    public List<Map.Entry<String, Integer>> sortByFrequency(Map<String, Integer> tagCounts){
        ArrayList<Map.Entry<String, Integer>> byFrequency = new ArrayList<>(tagCounts.entrySet());

        byFrequency.sort(Map.Entry.comparingByValue());
        return byFrequency;
    }
}
