package org.gr.compiler;
 
import java.util.List;
import java.util.Map;
 
// Contenedor del resultado del analisis semantico.
public class SemanticResult {
    private final Map<String, DeviceInfo> devices;
    private final List<RuleInfo>          rules;
    private final List<String>            errors;
 
    public SemanticResult(Map<String, DeviceInfo> devices,
                          List<RuleInfo> rules,
                          List<String> errors) {
        this.devices = devices;
        this.rules   = rules;
        this.errors  = errors;
    }
 
    public Map<String, DeviceInfo> getDevices() { return devices; }
    public List<RuleInfo>          getRules()   { return rules; }
    public List<String>            getErrors()  { return errors; }
    public boolean hasErrors()                  { return !errors.isEmpty(); }

    public List<RuleInfo> getReglas() {
    return this.rules;
}
}
 