package agents;

import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import models.PR;

public class PRAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("[PRAgent] Iniciando agente: " + getLocalName());
        addBehaviour(new PROneShotBehaviour());
    }

    @Override
    protected void takeDown() {
        System.out.println("[PRAgent] Agente " + getLocalName() + " finalizado y eliminado.\n");
    }

    private class PROneShotBehaviour extends OneShotBehaviour {
        @Override
        public void action() {
            // Modelo polinomial de grado 2 (cuadrático)
            PR pr = new PR(2);

            // 1. Inicializar dataset hardcodeado (Temperatura vs Rendimiento de proceso)
            double[] temperature = {10, 20, 30, 40, 50, 60, 70, 80, 90};
            double[] yield       = {18.2, 31.5, 49.8, 72.1, 98.4, 129.0, 163.5, 202.2, 245.0};
            pr.setDataset(temperature, yield);

            // 2. Calcular parámetros óptimos (betas)
            pr.fit();

            // 3. Imprimir ecuación de regresión
            System.out.println("==================================================================");
            System.out.println("  POLYNOMIAL REGRESSION (PR - Grado 2) - Agente: " + myAgent.getLocalName());
            System.out.println("==================================================================");
            System.out.println("Ecuación: " + pr.getEquation());

            // 4 y 5. Realizar e imprimir 3 predicciones
            double[] testX = {25.0, 55.0, 100.0};
            System.out.println("Predicciones:");
            for (double xVal : testX) {
                System.out.printf("  Para x = %5.1f  -->  y_hat = %8.4f%n", xVal, pr.predict(xVal));
            }

            // 6. Calcular e imprimir R^2
            System.out.printf("Coeficiente de Determinación R^2: %.6f%n", pr.getRSquared());
            System.out.println("==================================================================");

            // Matar al agente al concluir
            myAgent.doDelete();
        }
    }
}