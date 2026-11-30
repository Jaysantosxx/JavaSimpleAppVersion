package sav.application;

import java.io.PrintStream;
import java.util.Comparator;
import java.util.List;
import sav.domain.algorithm.SortAlgorithm;
import sav.domain.algorithm.SortAlgorithms;
import sav.domain.element.ElementKind;
import sav.render.ConsoleRenderer;

public final class VisualizationService {

    private final PrintStream out;
    private final Pacer pacer;

    public VisualizationService(PrintStream out, Pacer pacer) {
        this.out = out;
        this.pacer = pacer;
    }

    public void run(VisualizationRequest request) {
        execute(request.kind(), request); // captura do curinga <?> em <T>
    }

    private <T> void execute(ElementKind<T> kind, VisualizationRequest request) {
        List<T> items = request.source() == VisualizationRequest.DataSource.RANDOM
                ? kind.random(request.size())
                : kind.parse(request.values());

        SortAlgorithm algorithm = SortAlgorithms.byName(request.algorithm());
        Comparator<T> comparator = request.order().apply(kind.naturalOrder());
        ConsoleRenderer<T> renderer = new ConsoleRenderer<>(kind, out);

        out.println("\nLista inicial:");
        renderer.render(items);
        pacer.pause(request.pauseMillis());

        algorithm.sort(items, comparator, snapshot -> {
            renderer.render(snapshot);
            pacer.pause(request.pauseMillis());
        });

        out.println("Lista final:");
        renderer.render(items);
    }
}