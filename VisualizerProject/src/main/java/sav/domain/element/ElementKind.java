package sav.domain.element;

import java.util.Comparator;
import java.util.List;

public interface ElementKind<T> {

    /** Converte "3,1,2" na lista de elementos do tipo. */
    List<T> parse(String csv);

    /** Gera uma lista aleatória com {@code size} elementos. */
    List<T> random(int size);

    /** Ordem natural do tipo. */
    Comparator<T> naturalOrder();

    /** Altura (em asteriscos) da barra que representa o elemento. */
    int barHeight(T item);
}