package ua.kpi.task1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LongestLineFinder {
    private final String fileName;

    public LongestLineFinder(String fileName){
        this.fileName = fileName;

    }

    public String findLongestLine(){
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){

            String currentLine;
            String longestLine = "";
            int maxWordCount = 0;

            while ((currentLine = reader.readLine()) != null){

                if (currentLine.isBlank()){
                    continue;
                }

                int wordCount = currentLine.strip().split("\\s+").length;

                if (wordCount > maxWordCount){
                    maxWordCount = wordCount;
                    longestLine = currentLine;
                }

            }

            return longestLine;
        }

        catch(IOException ex){
            System.out.println(ex.getMessage());
            return null;
        }
    }
}

