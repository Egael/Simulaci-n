package agents;

import jade.core.Agent;
import jade.core.behaviours.OneShotBehaviour;
import models.MLR;

public class MLRAgent extends Agent {

    @Override
    protected void setup() {
        System.out.println("[MLRAgent] Iniciando agente: " + getLocalName());
        addBehaviour(new MLROneShotBehaviour());
    }

    @Override
    protected void takeDown() {
        System.out.println("[MLRAgent] Agente " + getLocalName() + " finalizado y eliminado.\n");
    }

    private class MLROneShotBehaviour extends OneShotBehaviour {
        @Override
        public void action() {
            MLR mlr = new MLR();

            // 1. Inicializar dataset hardcodeado (Caso Benetton completo: x1 = Advertising, x2 = Year -> y = Sales)
            double[][] features = {
                {23, 1},
                {26, 2},
                {30, 3},
                {34, 4},
                {43, 5},
                {48, 6},
                {52, 7},
                {57, 8},
                {58, 9}
            };
            double[] sales = {651, 762, 856, 1063, 1190, 1298, 1421, 1440, 1518};
            mlr.setDataset(features, sales);

            // 2. Calcular parámetros óptimos (betas)
            mlr.fit();

            // 3. Imprimir ecuación de regresión
            System.out.println("==================================================================");
            System.out.println("  MULTIPLE LINEAR REGRESSION (MLR) - Agente: " + myAgent.getLocalName());
            System.out.println("==================================================================");
            System.out.println("Ecuación: " + mlr.getEquation());

            // 4 y 5. Realizar e imprimir 3 predicciones
            double[][] testInputs = {
                {30.0, 3.0},   // Dato conocido del dataset
                {60.0, 10.0},  // Proyección año 10 con 60M de publicidad
                {65.0, 11.0}   // Proyección año 11 con 65M de publicidad
            };
            System.out.println("Predicciones:");
            for (double[] row : testInputs) {
                System.out.printf("  Para (x_1 = %5.1f, x_2 = %4.1f)  -->  y_hat = %8.4f%n",
                        row[0], row[1], mlr.predict(row));
            }

            // 6. Calcular e imprimir R^2
            System.out.printf("Coeficiente de Determinación R^2: %.6f%n", mlr.getRSquared());
            System.out.println("==================================================================");

            // Matar al agente al concluir
            myAgent.doDelete();
        }
    }
}