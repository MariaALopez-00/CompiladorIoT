package org.gr.compiler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.List;
import org.antlr.v4.runtime.*;
import org.gr.compiler.antlr.*;

// Compilador   
public class Main {

    public static void main(String[] args) throws IOException {

        if (args.length == 0) {
            System.err.println("Uso: java org.gr.compiler.Main <archivo.gr> [salida.json]");
            System.exit(1);
        }

        Path input = Path.of(args[0]);
        if (!Files.exists(input)) {
            System.err.println("Error: no existe el archivo: " + input);
            System.exit(1);
        }

        //  1. Análisis Lexico 
        CollectingErrorListener lexerErrors = new CollectingErrorListener();
        IoTProjectDslLexer lexer = new IoTProjectDslLexer(
                CharStreams.fromPath(input, StandardCharsets.UTF_8));
        lexer.removeErrorListeners();
        lexer.addErrorListener(lexerErrors);

        System.out.println("\n------- TABLA DE TOKENS -------");
        lexer.reset(); // Reinicia el lector
        for (Token token : lexer.getAllTokens()) {
            System.out.printf("Token: %-8s -> Texto: '%s'\n", lexer.getVocabulary().getSymbolicName(token.getType()), token.getText());
        }
        lexer.reset();

        // 2. Análisis Sintactico 
        CollectingErrorListener parserErrors = new CollectingErrorListener();
        IoTProjectDslParser parser = new IoTProjectDslParser(new CommonTokenStream(lexer));
        parser.removeErrorListeners();
        parser.addErrorListener(parserErrors);

        IoTProjectDslParser.ProgramContext program = parser.program();
        System.out.println("\n------- ÁRBOL SINTÁCTICO --------");
        printTreeHierarchy(program, 0, parser.getRuleNames());
        System.out.println();

        if (lexerErrors.hasErrors() || parserErrors.hasErrors()) {
            System.err.println("Errores lexico/sintacticos:");
            for (String e : lexerErrors.getErrors())  System.err.println("  [lexico]      " + e);
            for (String e : parserErrors.getErrors()) System.err.println("  [sintactico]  " + e);
            System.exit(1);
        }

        // ── 3. Semantico ──────────────────────────────────────────────────────
        SemanticResult result = new SemanticAnalyzer().analyze(program);

        if (result.hasErrors()) {
            System.err.println("Errores semanticos:");
            for (String e : result.getErrors()) System.err.println("  - " + e);
            System.exit(1);
        }

        // ── 4. JSON ────────────────────────────────────────────────────────────
        String json = new JsonEmitter().toJson(result.getDevices(), result.getRules());

        if (args.length > 1) {
            Path output = Path.of(args[1]);
            Files.writeString(output, json, StandardCharsets.UTF_8);
            System.out.println("Compilacion exitosa → " + output);
        } else {
            System.out.println("Compilacion exitosa. Representacion intermedia:");
            System.out.println(json);
        }
    }

    // Imprime el árbol sintáctico en cascada
    private static void printTreeHierarchy(org.antlr.v4.runtime.tree.ParseTree node, int level, String[] ruleNames) {
    String indent = "  ".repeat(level);
    
    String nodeText;
    if (node instanceof org.antlr.v4.runtime.tree.RuleNode) {
        int ruleIndex = ((org.antlr.v4.runtime.tree.RuleNode) node).getRuleContext().getRuleIndex();
        nodeText = ruleNames[ruleIndex]; 
    } else {
        nodeText = node.getText();
    }
    
    if (!nodeText.equals("<EOF>") && !nodeText.trim().isEmpty()) {
        System.out.println(indent + nodeText);
    }
    
    // Visitar todos los nodos hijos
    for (int i = 0; i < node.getChildCount(); i++) {
        printTreeHierarchy(node.getChild(i), level + 1, ruleNames);
    }
}
}