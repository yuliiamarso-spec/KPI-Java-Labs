package ua.kpi.task2;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;

public class CaesarReader extends FilterReader {
    private final char key;

    public CaesarReader(Reader in, char key){
        super(in);
        this.key = key;
    }

    @Override
    public int read() throws IOException {
        int c = super.read();
        if (c != -1) {
            return (char) (c - key);
        }
        return -1;
    }
}
