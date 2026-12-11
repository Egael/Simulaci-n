package agents;

import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import models.SLR;

public class SLRAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("[SLRAgent] Iniciando agente: " + getLocalName());
        addBehaviour(new SLROneShotBehaviour());
    }

    @Override
    protected void takeDown() {
        System.out.println("[SLRAgent] Agente " + getLocalName() + " finalizado y eliminado.\n");
    }

    private class SLROneShotBehaviour extends OneShotBehaviour {
        @Override
        public void action() {
            SLR slr = new SLR();

            // 1. Inicializar dataset hardcodeado (Caso Benetton: Advertising vs Sales)
            double[] advertising = {23, 26, 30, 34, 43, 48, 52, 57, 58};
            double[] sales       = {651, 762, 856, 1063, 1190, 1298, 1421, 1440, 1518};
            slr.setDataset(advertising, sales);

            // 2. Calcular parámetros óptimos (betas)
            slr.fit();

            // 3. Imprimir ecuación de regresión
            System.out.println("==================================================================");
            System.out.println("  SIMPLE LINEAR REGRESSION (SLR) - Agente: " + myAgent.getLocalName());
            System.out.println("==================================================================");
            System.out.println("Ecuación: " + slr.getEquation());

            // 4 y 5. Realizar e imprimir 3 predicciones
            double[] testX = {17.0, 35.0, 62.0};
            System.out.println("Predicciones:");
            for (double xVal : testX) {
                System.out.printf("  Para x = %5.1f  -->  y_hat = %8.4f%n", xVal, slr.predict(xVal));
            }

            // 6. Calcular e imprimir R^2
            System.out.printf("Coeficiente de Determinación R^2: %.6f%n", slr.getRSquared());
            System.out.println("==================================================================");

            // 5 (Instrucción general). Matar al agente al concluir
            myAgent.doDelete();
        }
    }
}