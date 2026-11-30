package sav.render;

import java.io.PrintStream;
import java.util.List;

import sav.domain.element.ElementKind;

public final class ConsoleRenderer<T> {

    private static final int SPACING = 3;

    private final ElementKind<T> kind;
    private final PrintStream out;

    public ConsoleRenderer(ElementKind<T> kind, PrintStream out) {
        this.kind = kind;
        this.out = out;
    }

    public void render(List<T> items) {
        int max = items.stream().mapToInt(kind::barHeight).max().orElse(0);
        int top = items.isEmpty() ? 0 : Math.max(max, 1);

        for (int level = top; level > 0; level--) {
            StringBuilder line = new StringBuilder();
            for (T item : items) {
                int height = kind.barHeight(item);
                boolean filled = height >= level || (height < 0 && level == 1);
                line.append(filled ? "*".repeat(SPACING) : " ".repeat(SPACING)).append(' ');
            }
            out.println(line);
        }
        out.println(items);
        out.println();
    }
}