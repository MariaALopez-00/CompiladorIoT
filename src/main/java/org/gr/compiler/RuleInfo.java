package org.gr.compiler;
 
// Representa una regla a revisar por el compilador
public class RuleInfo {
    private final String estadoVar; // variable de estado (ej: T, Light)
    private final String operador;  // ">" o "<"
    private final String numero;    // valor umbral
    private final String objetoId;  // actuador a encender
 
    public RuleInfo(String estadoVar, String operador, String numero, String objetoId) {
        this.estadoVar = estadoVar;
        this.operador  = operador;
        this.numero    = numero;
        this.objetoId  = objetoId;
    }
 
    public String getEstadoVar() { return estadoVar; }
    public String getOperador()  { return operador; }
    public String getNumero()    { return numero; }
    public String getObjetoId()  { return objetoId; }
}