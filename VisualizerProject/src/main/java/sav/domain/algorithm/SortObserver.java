package sav.domain.algorithm;

import java.util.List;

@FunctionalInterface
public interface SortObserver<T> {

    /** Chamado ao fim de cada etapa relevante; a lista recebida é somente leitura. */
    void onStep(List<T> snapshot);

    static <T> SortObserver<T> none() {
        return snapshot -> { };
    }
}