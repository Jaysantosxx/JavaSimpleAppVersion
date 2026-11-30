package sav.domain;

import java.util.Comparator;

public enum SortOrder {
    ASCENDING("az"),
    DESCENDING("za");

    private final String code;

    SortOrder(String code) {
        this.code = code;
    }

    public static SortOrder fromCode(String code) {
        for (SortOrder order : values()) {
            if (order.code.equalsIgnoreCase(code)) {
                return order;
            }
        }
        throw new IllegalArgumentException("Ordem inválida: '" + code + "' (use az ou za).");
    }

    public <T> Comparator<T> apply(Comparator<T> natural) {
        return this == ASCENDING ? natural : natural.reversed();
    }
}