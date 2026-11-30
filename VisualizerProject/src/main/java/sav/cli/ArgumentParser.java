package sav.cli;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import sav.application.VisualizationRequest;
import sav.application.VisualizationRequest.DataSource;
import sav.domain.SortOrder;
import sav.domain.element.ElementKinds;

public final class ArgumentParser {

    public static final String USAGE = """
            Uso: java -jar sav.jar t=<n|c> [a=<bubble|selection|quick>] [o=<az|za>] [s=<ms>]
                                   in=r r=<tamanho>   (lista aleatória)
                                   v=<a,b,c,...>      (lista manual)
            Exemplos:
              t=n in=r r=8 a=quick
              t=c v=d,b,a,c o=za s=0
            """;

    private static final Set<String> KNOWN_KEYS = Set.of("a", "t", "o", "in", "r", "v", "s");
    private static final long DEFAULT_PAUSE_MILLIS = 500;

    private ArgumentParser() { }

    public static VisualizationRequest parse(String[] args) {
        Map<String, String> params = toMap(args);

        String type = require(params, "t");
        String algorithm = params.getOrDefault("a", "bubble");
        SortOrder order = SortOrder.fromCode(params.getOrDefault("o", "az"));
        long pause = parseNonNegative(params.getOrDefault("s", String.valueOf(DEFAULT_PAUSE_MILLIS)), "s");

        DataSource source = resolveSource(params);
        int size = 0;
        String values = null;
        if (source == DataSource.RANDOM) {
            size = (int) parseNonNegative(require(params, "r"), "r");
            if (size == 0) {
                throw new IllegalArgumentException("O parâmetro 'r' deve ser maior que zero.");
            }
        } else {
            values = require(params, "v");
        }

        return new VisualizationRequest(algorithm, ElementKinds.fromCode(type), order, source, size, values, pause);
    }

    private static Map<String, String> toMap(String[] args) {
        Map<String, String> params = new HashMap<>();
        for (String arg : args) {
            int eq = arg.indexOf('=');
            if (eq <= 0) {
                throw new IllegalArgumentException("Argumento inválido: '" + arg + "' (use chave=valor).");
            }
            String key = arg.substring(0, eq).toLowerCase();
            if (!KNOWN_KEYS.contains(key)) {
                throw new IllegalArgumentException("Parâmetro desconhecido: '" + key + "'.");
            }
            params.put(key, arg.substring(eq + 1));
        }
        return params;
    }

    private static DataSource resolveSource(Map<String, String> params) {
        String in = params.get("in");
        if (in == null) {
            return params.containsKey("v") ? DataSource.MANUAL : DataSource.RANDOM;
        }
        return in.equalsIgnoreCase("r") ? DataSource.RANDOM : DataSource.MANUAL;
    }

    private static String require(Map<String, String> params, String key) {
        String value = params.get(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Parâmetro obrigatório ausente: '" + key + "'.");
        }
        return value;
    }

    private static long parseNonNegative(String value, String key) {
        try {
            long parsed = Long.parseLong(value.trim());
            if (parsed < 0) {
                throw new NumberFormatException();
            }
            return parsed;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("O parâmetro '" + key + "' deve ser um inteiro não negativo.");
        }
    }
}