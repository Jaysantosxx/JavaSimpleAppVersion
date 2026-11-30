package sav.cli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import sav.application.VisualizationRequest;
import sav.application.VisualizationRequest.DataSource;
import sav.domain.SortOrder;

class ArgumentParserTest {

    @Test
    void parsesRandomRequest() {
        VisualizationRequest r = ArgumentParser.parse(new String[]{"a=quick", "t=n", "o=za", "in=r", "r=8", "s=0"});
        assertEquals("quick", r.algorithm());
        assertEquals(SortOrder.DESCENDING, r.order());
        assertEquals(DataSource.RANDOM, r.source());
        assertEquals(8, r.size());
        assertEquals(0, r.pauseMillis());
    }

    @Test
    void parsesManualRequestWithDefaults() {
        VisualizationRequest r = ArgumentParser.parse(new String[]{"t=c", "v=d,b,a"});
        assertEquals("bubble", r.algorithm());
        assertEquals(SortOrder.ASCENDING, r.order());
        assertEquals(DataSource.MANUAL, r.source());
        assertEquals("d,b,a", r.values());
        assertEquals(500, r.pauseMillis());
    }

    @Test
    void missingTypeIsReportedInsteadOfNullPointer() {
        assertThrows(IllegalArgumentException.class, () -> ArgumentParser.parse(new String[]{"in=r", "r=5"}));
    }

    @Test
    void randomWithoutSizeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> ArgumentParser.parse(new String[]{"t=n", "in=r"}));
    }

    @Test
    void unknownKeyAndMalformedArgumentAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> ArgumentParser.parse(new String[]{"t=n", "x=1", "r=3"}));
        assertThrows(IllegalArgumentException.class, () -> ArgumentParser.parse(new String[]{"t=n", "semigual"}));
    }
}