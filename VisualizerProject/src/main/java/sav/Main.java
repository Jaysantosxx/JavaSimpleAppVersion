package sav;

import sav.application.Pacer;
import sav.application.VisualizationRequest;
import sav.application.VisualizationService;
import sav.cli.ArgumentParser;

public final class Main {

    private Main() { }

    public static void main(String[] args) {
        try {
            VisualizationRequest request = ArgumentParser.parse(args);
            new VisualizationService(System.out, Pacer.threadSleep()).run(request);
        } catch (IllegalArgumentException e) {
            System.err.println("Erro: " + e.getMessage());
            System.err.println();
            System.err.println(ArgumentParser.USAGE);
            System.exit(1);
        }
    }
}