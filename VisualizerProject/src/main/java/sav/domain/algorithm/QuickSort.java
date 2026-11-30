package sav.domain.algorithm;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public final class QuickSort implements SortAlgorithm {

    @Override
    public String name() {
        return "quick";
    }

    @Override
    public <T> void sort(List<T> items, Comparator<? super T> comparator, SortObserver<T> observer) {
        sort(items, 0, items.size() - 1, comparator, observer, Collections.unmodifiableList(items));
    }

    private <T> void sort(List<T> items, int low, int high,
                          Comparator<? super T> comparator, SortObserver<T> observer, List<T> view) {
        if (low >= high) {
            return;
        }
        int pivotIndex = partition(items, low, high, comparator);
        observer.onStep(view);
        sort(items, low, pivotIndex - 1, comparator, observer, view);
        sort(items, pivotIndex + 1, high, comparator, observer, view);
    }

    private <T> int partition(List<T> items, int low, int high, Comparator<? super T> comparator) {
        T pivot = items.get(high);
        int boundary = low;
        for (int j = low; j < high; j++) {
            if (comparator.compare(items.get(j), pivot) < 0) {
                Collections.swap(items, boundary++, j);
            }
        }
        Collections.swap(items, boundary, high);
        return boundary;
    }
}