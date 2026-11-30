package sav.domain.algorithm;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class BubbleSort implements SortAlgorithm {

    @Override
    public String name() {
        return "bubble";
    }

    @Override
    public <T> void sort(List<T> items, Comparator<? super T> comparator, SortObserver<T> observer) {
        List<T> view = Collections.unmodifiableList(items);
        int n = items.size();
        for (int pass = 0; pass < n - 1; pass++) {
            boolean swapped = false;
            for (int j = 0; j < n - pass - 1; j++) {
                if (comparator.compare(items.get(j), items.get(j + 1)) > 0) {
                    Collections.swap(items, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                return; // já ordenada: encerra sem passadas extras
            }
            observer.onStep(view);
        }
    }
}