package sav.domain.element;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public final class NumberKind implements ElementKind<Integer> {

    private static final int MIN_RANDOM = -30;
    private static final int MAX_RANDOM = 30;

    private final Random random;

    public NumberKind() {
        this(new Random());
    }

    public NumberKind(Random random) {
        this.random = random;
    }

    @Override
    public List<Integer> parse(String csv) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : csv.split(",")) {
            String trimmed = token.trim();
            try {
                numbers.add(Integer.parseInt(trimmed));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Valor numérico inválido: '" + trimmed + "'.");
            }
        }
        return numbers;
    }

    @Override
    public List<Integer> random(int size) {
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add(random.nextInt(MAX_RANDOM - MIN_RANDOM + 1) + MIN_RANDOM);
        }
        // Comportamento original preservado: negativos ficam antes dos positivos.
        int boundary = 0;
        for (int i = 0; i < size; i++) {
            if (list.get(i) < 0) {
                Collections.swap(list, i, boundary++);
            }
        }
        return list;
    }

    @Override
    public Comparator<Integer> naturalOrder() {
        return Comparator.naturalOrder();
    }

    @Override
    public int barHeight(Integer item) {
        return item;
    }
}