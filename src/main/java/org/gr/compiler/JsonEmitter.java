package org.gr.compiler;

import java.util.*;

/**
 * Emite la representacion intermedia JSON del programa compilado.
 *
 * {
 *   "sensores": [ { "nombre": "termistor",    "estadoVar": "T" }, ... ],
 *   "actuadores": [ { "nombre": "ventilador" }, ... ],
 *   "reglas":   [ { "var": "T", "op": ">", "valor": 27, "encender": "ventilador" }, ... ]
 * }
 */
public class JsonEmitter {

    public String toJson(Map<String, DeviceInfo> devices, List<RuleInfo> rules) {
        StringBuilder out = new StringBuilder();
        out.append("{\n");

        // sensores
        List<DeviceInfo> sensores = devices.values().stream()
            .filter(d -> d.getTipo() == DeviceInfo.Tipo.SENSOR).toList();
        out.append("  \"sensores\": [\n");
        for (int i = 0; i < sensores.size(); i++) {
            DeviceInfo d = sensores.get(i);
            out.append("    { \"nombre\": \"").append(d.getNombre()).append("\"");
            if (d.getEstadoVar() != null)
                out.append(", \"estadoVar\": \"").append(d.getEstadoVar()).append("\"");
            out.append(" }");
            if (i < sensores.size() - 1) out.append(",");
            out.append("\n");
        }
        out.append("  ],\n");

        // actuadores
        List<DeviceInfo> actuadores = devices.values().stream()
            .filter(d -> d.getTipo() == DeviceInfo.Tipo.OBJETO).toList();
        out.append("  \"actuadores\": [\n");
        for (int i = 0; i < actuadores.size(); i++) {
            out.append("    { \"nombre\": \"").append(actuadores.get(i).getNombre()).append("\" }");
            if (i < actuadores.size() - 1) out.append(",");
            out.append("\n");
        }
        out.append("  ],\n");

        // reglas
        out.append("  \"reglas\": [\n");
        for (int i = 0; i < rules.size(); i++) {
            RuleInfo r = rules.get(i);
            out.append("    { \"var\": \"").append(r.getEstadoVar())
               .append("\", \"op\": \"").append(r.getOperador())
               .append("\", \"valor\": ").append(r.getNumero())
               .append(", \"encender\": \"").append(r.getObjetoId()).append("\" }");
            if (i < rules.size() - 1) out.append(",");
            out.append("\n");
        }
        out.append("  ]\n}\n");

        return out.toString();
    }
}
