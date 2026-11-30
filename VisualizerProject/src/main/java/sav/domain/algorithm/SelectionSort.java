package sav.domain.algorithm;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class SelectionSort implements SortAlgorithm {

    @Override
    public String name() {
        return "selection";
    }

    @Override
    public <T> void sort(List<T> items, Comparator<? super T> comparator, SortObserver<T> observer) {
        List<T> view = Collections.unmodifiableList(items);
        int n = items.size();
        for (int i = 0; i < n - 1; i++) {
            int best = i;
            for (int j = i + 1; j < n; j++) {
                if (comparator.compare(items.get(j), items.get(best)) < 0) {
                    best = j;
                }
            }
            if (best != i) {
                Collections.swap(items, i, best);
                observer.onStep(view);
            }
        }
    }
}