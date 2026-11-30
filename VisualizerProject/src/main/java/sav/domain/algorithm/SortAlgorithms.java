package sav.domain.algorithm;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class SortAlgorithms {

    private static final Map<String, SortAlgorithm> REGISTRY = new LinkedHashMap<>();

    static {
        register(new BubbleSort());
        register(new SelectionSort());
        register(new QuickSort());
    }

    private SortAlgorithms() { }

    private static void register(SortAlgorithm algorithm) {
        REGISTRY.put(algorithm.name(), algorithm);
    }

    public static SortAlgorithm byName(String name) {
        SortAlgorithm algorithm = REGISTRY.get(name.toLowerCase());
        if (algorithm == null) {
            throw new IllegalArgumentException(
                    "Algoritmo desconhecido: '" + name + "' (disponíveis: " + names() + ").");
        }
        return algorithm;
    }

    public static Set<String> names() {
        return REGISTRY.keySet();
    }
}