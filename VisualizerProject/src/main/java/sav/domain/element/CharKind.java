package sav.domain.element;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public final class CharKind implements ElementKind<Character> {

    private static final int ALPHABET_SIZE = 26;

    private final Random random;

    public CharKind() {
        this(new Random());
    }

    public CharKind(Random random) {
        this.random = random;
    }

    @Override
    public List<Character> parse(String csv) {
        List<Character> chars = new ArrayList<>();
        for (String token : csv.split(",")) {
            String trimmed = token.trim();
            if (trimmed.length() != 1 || !Character.isLetter(trimmed.charAt(0))) {
                throw new IllegalArgumentException("Caractere inválido: '" + trimmed + "' (use uma letra por item).");
            }
            chars.add(trimmed.charAt(0));
        }
        return chars;
    }

    @Override
    public List<Character> random(int size) {
        if (size > ALPHABET_SIZE) {
            throw new IllegalArgumentException(
                    "O tamanho da lista de caracteres não pode exceder " + ALPHABET_SIZE + ".");
        }
        List<Character> list = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            list.add((char) ('A' + random.nextInt(ALPHABET_SIZE)));
        }
        return list;
    }

    @Override
    public Comparator<Character> naturalOrder() {
        return Comparator.comparing(Character::toUpperCase);
    }

    @Override
    public int barHeight(Character item) {
        return Character.toUpperCase(item) - 'A' + 1;
    }
}