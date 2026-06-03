# Proyecto DSL (.gr) - Compilador Basico

Este proyecto implementa un compilador sencillo para un DSL de gestion de proyectos.

## Que cumple del enunciado

- Analisis lexico (tokens ANTLR)
- Analisis sintactico (gramatica ANTLR)
- Analisis semantico:
  - tareas declaradas
  - redeclaraciones
  - dependencias validas
  - duracion mayor que cero
- Traduccion dirigida por la sintaxis: salida JSON
- Archivos fuente del lenguaje con extension `.gr`

## Sintaxis del DSL

```ebnf
programa      ::= sentencia* EOF
sentencia     ::= declaracionTarea ";" | declaracionDep ";"
declaracionTarea ::= "tarea" ID "duracion" INT
declaracionDep   ::= "tarea" ID "depende" ID
```

Ejemplo valido:

```txt
tarea A duracion 5;
tarea B duracion 3;
tarea B depende A;
```

## Requisitos

- Java 17 o superior
- Conexion a internet solo la primera vez (para descargar ANTLR jar)

## Ejecutar en macOS/Linux

```sh
chmod +x scripts/*.sh
./scripts/compile.sh
./scripts/run.sh examples/ok.gr
```

Guardar salida JSON en archivo:

```sh
./scripts/run.sh examples/ok.gr salida.json
```

## Ejecutar en Windows (CMD o PowerShell)

```bat
scripts\compile.bat
scripts\run.bat examples\ok.gr
```

Guardar salida JSON en archivo:

```bat
scripts\run.bat examples\ok.gr salida.json
```

## Casos de prueba incluidos

- `examples/ok.gr`: programa valido
- `examples/invalid_syntax.gr`: error sintactico (falta `;`)
- `examples/invalid_semantic.gr`: errores semanticos

## Entregables sugeridos para tu curso

- Codigo fuente del compilador (este repositorio)
- Gramatica ANTLR: `grammar/ProjectDsl.g4`
- Documento tecnico:
  - definicion del lenguaje
  - explicacion de fases
  - ejemplos validos e invalidos
- Video demo mostrando compilacion y deteccion de errores
