package sav.domain.element;

public final class ElementKinds {

    private ElementKinds() { }

    public static ElementKind<?> fromCode(String code) {
        return switch (code.toLowerCase()) {
            case "n" -> new NumberKind();
            case "c" -> new CharKind();
            default -> throw new IllegalArgumentException(
                    "Tipo de lista não suportado: '" + code + "' (use n ou c).");
        };
    }
}