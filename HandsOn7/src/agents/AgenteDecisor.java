package agents;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.OneShotBehaviour;
import jade.lang.acl.ACLMessage;

import javax.swing.JOptionPane;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteDecisor extends Agent {

    @Override
    protected void setup() {
        System.out.println("[AgenteDecisor] Iniciado: " + getLocalName());
        addBehaviour(new InputAndRoutingBehaviour());
        addBehaviour(new ReceiveResultBehaviour());
    }

    private Map<String, String> parseKeyValuePairs(String rawInput) {
        Map<String, String> map = new HashMap<>();
        String[] entries = rawInput.split("[;\\r\\n]+");
        for (String entry : entries) {
            entry = entry.trim();
            if (!entry.isEmpty() && !entry.startsWith("#") && entry.contains("=")) {
                String[] kv = entry.split("=", 2);
                map.put(kv[0].trim(), kv[1].trim());
            }
        }
        return map;
    }

    private class InputAndRoutingBehaviour extends OneShotBehaviour {
        @Override
        public void action() {
            String message =
                "Ingresa los datos en formato clave=valor separados por punto y coma (;)\n" +
                "O deja en blanco y presiona OK para leer desde 'datos.properties':\n\n" +
                "Ej. SLR:  X=1,2,3,4,5; Y=2.1,3.9,6.2,8.0,10.1\n" +
                "Ej. PR:   X=1,2,3,4,5; Y=2.1,8.0,18.2,32.1,50.0; grado=2\n" +
                "Ej. MLR:  X1=1,2,3,4; X2=10,20,30,40; Y=15,29,44,58\n" +
                "Ej. Estocástico: N=200; a=2.0; b=8.0; T_max=6.0";

            String userInput = JOptionPane.showInputDialog(null, message,
                    "Agente Decisor - Entrada de Datos", JOptionPane.QUESTION_MESSAGE);

            if (userInput == null) {
                System.out.println("[AgenteDecisor] Operación cancelada por el usuario.");
                myAgent.doDelete();
                return;
            }

            String payload = userInput.trim();
            if (payload.isEmpty()) {
                try {
                    List<String> lines = Files.readAllLines(Paths.get("datos.properties"));
                    payload = String.join("; ", lines);
                    System.out.println("[AgenteDecisor] Leyendo datos desde datos.properties...");
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, "No se encontró datos.properties y no se ingresaron datos.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                    myAgent.doDelete();
                    return;
                }
            }

            Map<String, String> parsed = parseKeyValuePairs(payload);
            String targetAgent;

            // REGLA DE INFERENCIA (Sin realizar cálculos):
            // Detecta vectores X/X1 e Y -> AgentePredictivo
            // Detecta ensayos N sin serie Y -> AgenteEstocastico
            if (parsed.containsKey("Y") && (parsed.containsKey("X") || parsed.containsKey("X1"))) {
                targetAgent = "predictivo";
                System.out.println("[AgenteDecisor] Inferencia: Vectores X e Y detectados -> Delegando a AgentePredictivo.");
            } else if (parsed.containsKey("N") && !parsed.containsKey("Y")) {
                targetAgent = "estocastico";
                System.out.println("[AgenteDecisor] Inferencia: Parámetro N sin serie Y detectado -> Delegando a AgenteEstocastico.");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Formato no reconocido. Verifica las claves (X, Y o N, a, b, T_max).",
                        "Error de Inferencia", JOptionPane.WARNING_MESSAGE);
                myAgent.doDelete(); 
                return;
            }

            // Comunicación directa punto a punto (ACLMessage.REQUEST sin DF)
            ACLMessage request = new ACLMessage(ACLMessage.REQUEST);
            request.addReceiver(new AID(targetAgent, AID.ISLOCALNAME));
            request.setContent(payload);
            send(request);
        }
    }

    private class ReceiveResultBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            ACLMessage reply = receive();
            if (reply != null) {
                if (reply.getPerformative() == ACLMessage.INFORM) {
                    System.out.println("\n================ RESULTADO FINAL (AGENTE DECISOR) ================");
                    System.out.println("Respuesta recibida de: " + reply.getSender().getLocalName());
                    System.out.println(reply.getContent());
                    System.out.println("==================================================================\n");

                    JOptionPane.showMessageDialog(null, reply.getContent(),
                            "Resultado de Simulación (" + reply.getSender().getLocalName() + ")",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            } else {
                block();
            }
        }
    }
}