package sav.domain.algorithm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class SortAlgorithmsTest {

    @ParameterizedTest
    @ValueSource(strings = {"bubble", "selection", "quick"})
    void sortsRandomListsAscendingAndDescending(String name) {
        SortAlgorithm algorithm = SortAlgorithms.byName(name);
        Random random = new Random(42);

        for (int round = 0; round < 200; round++) {
            List<Integer> input = new ArrayList<>();
            int size = random.nextInt(25);
            for (int i = 0; i < size; i++) {
                input.add(random.nextInt(41) - 20);
            }

            List<Integer> ascending = new ArrayList<>(input);
            algorithm.sort(ascending, Comparator.naturalOrder(), SortObserver.none());
            List<Integer> expectedAsc = new ArrayList<>(input);
            Collections.sort(expectedAsc);
            assertEquals(expectedAsc, ascending);

            List<Integer> descending = new ArrayList<>(input);
            algorithm.sort(descending, Comparator.<Integer>naturalOrder().reversed(), SortObserver.none());
            List<Integer> expectedDesc = new ArrayList<>(input);
            expectedDesc.sort(Comparator.reverseOrder());
            assertEquals(expectedDesc, descending);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"bubble", "selection", "quick"})
    void notifiesObserverOnlyWhenSomethingChanges(String name) {
        SortAlgorithm algorithm = SortAlgorithms.byName(name);

        List<Integer> sorted = new ArrayList<>(List.of(1, 2, 3, 4));
        List<Integer> steps = new ArrayList<>();
        algorithm.sort(sorted, Comparator.naturalOrder(), s -> steps.add(s.size()));
        if (!name.equals("quick")) {
            assertTrue(steps.isEmpty(), "lista já ordenada não deve gerar etapas em " + name);
        }

        List<Integer> unsorted = new ArrayList<>(List.of(4, 3, 2, 1));
        steps.clear();
        algorithm.sort(unsorted, Comparator.naturalOrder(), s -> steps.add(s.size()));
        assertTrue(!steps.isEmpty());
    }

    @ParameterizedTest
    @ValueSource(strings = {"bubble", "selection", "quick"})
    void snapshotIsReadOnly(String name) {
        SortAlgorithm algorithm = SortAlgorithms.byName(name);
        List<Integer> items = new ArrayList<>(List.of(3, 1, 2));
        algorithm.sort(items, Comparator.naturalOrder(), snapshot ->
                assertThrows(UnsupportedOperationException.class, () -> snapshot.add(99)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"bubble", "selection", "quick"})
    void handlesEmptyAndSingleElement(String name) {
        SortAlgorithm algorithm = SortAlgorithms.byName(name);
        List<Integer> empty = new ArrayList<>();
        algorithm.sort(empty, Comparator.naturalOrder(), SortObserver.none());
        assertTrue(empty.isEmpty());

        List<Integer> single = new ArrayList<>(List.of(7));
        algorithm.sort(single, Comparator.naturalOrder(), SortObserver.none());
        assertEquals(List.of(7), single);
    }

    @org.junit.jupiter.api.Test
    void unknownAlgorithmIsRejectedWithHelpfulMessage() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> SortAlgorithms.byName("heap"));
        assertTrue(e.getMessage().contains("bubble"));
    }
}