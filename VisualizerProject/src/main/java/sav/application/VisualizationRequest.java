package sav.application;
import sav.domain.SortOrder;
import sav.domain.element.ElementKind;

/**
 * Pedido já validado e tipado, vindo da camada de entrada (CLI).
 *
 * @param algorithm   nome do algoritmo (bubble, selection, quick)
 * @param kind        tipo de elemento (números ou caracteres)
 * @param order       crescente ou decrescente
 * @param source      de onde vêm os dados
 * @param size        quantidade de elementos (usado quando {@code source == RANDOM})
 * @param values      valores separados por vírgula (usado quando {@code source == MANUAL})
 * @param pauseMillis pausa entre as etapas, em milissegundos
 */
public record VisualizationRequest(
        String algorithm,
        ElementKind<?> kind,
        SortOrder order,
        DataSource source,
        int size,
        String values,
        long pauseMillis) {

    public enum DataSource { RANDOM, MANUAL }
}