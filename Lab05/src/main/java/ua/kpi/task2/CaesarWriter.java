package ua.kpi.task2;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

public class CaesarWriter extends FilterWriter {
    private final char key;

    public CaesarWriter(Writer out, char key){
        super(out);
        this.key = key;
    }

    @Override
    public void write(int c) throws IOException {
        c += key;
        super.write(c);
    }

}
