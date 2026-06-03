package org.gr.compiler;

import java.util.*;
import org.gr.compiler.antlr.IoTProjectDslParser;

/**
 * Analizador semantico del lenguaje.
 * Pasada 1 — recolecta declaraciones sensor / defObj.
 * Pasada 2 — valida estadoDecl e ifStmt.
 */
public class SemanticAnalyzer {

    public SemanticResult analyze(IoTProjectDslParser.ProgramContext program) {
        Map<String, DeviceInfo> devices   = new LinkedHashMap<>();
        Map<String, String>     estadoMap = new LinkedHashMap<>();
        List<RuleInfo>          rules     = new ArrayList<>();
        List<String>            errors    = new ArrayList<>();

        // ── Pasada 1: sensor / defObj ─────────────────────────────────────────
        for (IoTProjectDslParser.StatementContext stmt : program.statement()) {

            if (stmt.sensorDecl() != null) {
                String nombre = stmt.sensorDecl().ID().getText();
                if (devices.containsKey(nombre)) {
                    errors.add("'" + nombre + "' ya fue declarado.");
                } else {
                    devices.put(nombre, new DeviceInfo(nombre, DeviceInfo.Tipo.SENSOR));
                }
            }

            if (stmt.objDecl() != null) {
                String nombre = stmt.objDecl().ID().getText();
                if (devices.containsKey(nombre)) { // Evita que existan identificadores duplicados
                    errors.add("'" + nombre + "' ya fue declarado.");
                } else {
                    devices.put(nombre, new DeviceInfo(nombre, DeviceInfo.Tipo.OBJETO));
                }
            }
        }

        // ── Pasada 2: estadoDecl / ifStmt ─────────────────────────────────────
        for (IoTProjectDslParser.StatementContext stmt : program.statement()) {

            // T = estado termistor;
            if (stmt.estadoDecl() != null) {
                IoTProjectDslParser.EstadoDeclContext e = stmt.estadoDecl();
                String varNombre    = e.ID(0).getText();
                String sensorNombre = e.ID(1).getText();

                if (estadoMap.containsKey(varNombre)) {
                    errors.add("La variable '" + varNombre + "' ya fue asignada.");
                    continue;
                }
                if (!devices.containsKey(sensorNombre)) { // Valida que un sensor exista
                    errors.add("El sensor '" + sensorNombre + "' no fue declarado.");
                    continue;
                }
                if (devices.get(sensorNombre).getTipo() != DeviceInfo.Tipo.SENSOR) {
                    errors.add("'" + sensorNombre + "' no es un sensor.");
                    continue;
                }

                estadoMap.put(varNombre, sensorNombre);
                devices.get(sensorNombre).setEstadoVar(varNombre);
            }

            if (stmt.ifStmt() != null) {
                IoTProjectDslParser.IfStmtContext ifCtx = stmt.ifStmt();
                String varNombre = ifCtx.ID(0).getText(); // debe ser variable de estado
                String objetoId  = ifCtx.ID(1).getText(); // debe ser defObj
                String operador  = ifCtx.op().getText();
                String numero    = ifCtx.NUMERO().getText();

                if (!estadoMap.containsKey(varNombre)) {
                    errors.add("'" + varNombre + "' no es una variable de estado declarada.");
                    continue;
                }
                if (!devices.containsKey(objetoId)) {
                    errors.add("El objeto '" + objetoId + "' no fue declarado.");
                    continue;
                }
                if (devices.get(objetoId).getTipo() != DeviceInfo.Tipo.OBJETO) {
                    errors.add("'" + objetoId + "' no es un defObj; 'encender' solo aplica a actuadores.");
                    continue;
                }
                if (varNombre.equals(objetoId)) {
                    errors.add("La variable y el objeto destino no pueden tener el mismo nombre.");
                    continue;
                }

                rules.add(new RuleInfo(varNombre, operador, numero, objetoId));
            }
        }

        return new SemanticResult(devices, rules, errors);
    }
}