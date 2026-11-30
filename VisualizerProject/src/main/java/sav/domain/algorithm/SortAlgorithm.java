package sav.domain.algorithm;

import java.util.Comparator;
import java.util.List;

public interface SortAlgorithm {

    String name();

    <T> void sort(List<T> items, Comparator<? super T> comparator, SortObserver<T> observer);
}