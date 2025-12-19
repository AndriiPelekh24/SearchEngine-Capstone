package search.tests;

import org.junit.jupiter.api.Test;
import search.file.FileReader;

import static org.junit.jupiter.api.Assertions.*;


import java.io.IOException;
import java.util.ArrayList;

public class FileReaderUnitTest {

    @Test
    public void readFileTest() throws IOException {
        ArrayList<String> names = new ArrayList<>();
        names = FileReader.readFile("test.txt", names);

        assertNotNull(names);
        assertFalse(names.isEmpty());
        assertTrue(names.size() > 0);
    }

    @Test
    public void readFileNotFoundTest() {
        ArrayList<String> names = new ArrayList<>();
        names = FileReader.readFile("null.txt", names);

        assertNull(names);
    }
}