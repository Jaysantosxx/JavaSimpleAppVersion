package sav.application;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

import sav.cli.ArgumentParser;

class VisualizationServiceTest {

    private String run(String... args) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        new VisualizationService(out, Pacer.none()).run(ArgumentParser.parse(args));
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void numbersEndSorted() {
        String output = run("t=n", "v=3,1,2", "s=0");
        assertTrue(output.contains("Lista inicial:"));
        assertTrue(output.trim().endsWith("[1, 2, 3]"));
    }

    @Test
    void descendingCharsEndSorted() {
        String output = run("t=c", "v=b,d,a,c", "o=za", "a=selection", "s=0");
        assertTrue(output.trim().endsWith("[d, c, b, a]"));
    }

    @Test
    void listLargerThanTenStillFinishesSorted() {
        String output = run("t=n", "v=15,14,13,12,11,10,9,8,7,6,5,4,3,2,1", "a=bubble", "s=0");
        assertTrue(output.trim().endsWith("[1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15]"));
    }

    @Test
    void randomRequestRunsToCompletion() {
        assertTrue(run("t=n", "in=r", "r=40", "s=0").contains("Lista final:"));
    }
}