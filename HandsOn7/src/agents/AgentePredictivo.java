package agents;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import models.PredictiveEngine;

import java.util.HashMap;
import java.util.Map;

public class AgentePredictivo extends Agent {

    @Override
    protected void setup() {
        System.out.println("[AgentePredictivo] Listo y esperando solicitudes en: " + getLocalName());
        addBehaviour(new CyclicBehaviour() {
            @Override
            public void action() {
                ACLMessage msg = receive();
                if (msg != null) {
                    if (msg.getPerformative() == ACLMessage.REQUEST) {
                        System.out.println("[AgentePredictivo] Solicitud recibida. Ejecutando modelo...");
                        Map<String, String> params = parseParams(msg.getContent());
                        String result = PredictiveEngine.executeFromParams(params);

                        ACLMessage reply = msg.createReply();
                        reply.setPerformative(ACLMessage.INFORM);
                        reply.setContent(result);
                        send(reply);
                    }
                } else {
                    block();
                }
            }
        });
    }

    private Map<String, String> parseParams(String content) {
        Map<String, String> map = new HashMap<>();
        for (String pair : content.split("[;\\r\\n]+")) {
            pair = pair.trim();
            if (!pair.isEmpty() && !pair.startsWith("#") && pair.contains("=")) {
                String[] kv = pair.split("=", 2);
                map.put(kv[0].trim(), kv[1].trim());
            }
        }
        return map;
    }
}