package org.gr.compiler;
 
// Representa un cada token declarado en el codigo fuente
public class DeviceInfo {
 
    public enum Tipo { SENSOR, OBJETO }
 
    private final String nombre;
    private final Tipo   tipo;
    private String       estadoVar = null;
 
    public DeviceInfo(String nombre, Tipo tipo) {
        this.nombre = nombre;
        this.tipo   = tipo;
    }
 
    public String getNombre()    { return nombre; }
    public Tipo   getTipo()      { return tipo; }
    public String getEstadoVar() { return estadoVar; }
 
    public void setEstadoVar(String var) { this.estadoVar = var; }
}
 
