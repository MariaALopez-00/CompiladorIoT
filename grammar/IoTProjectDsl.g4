grammar IoTProjectDsl;

//  Reglas del Parser
program
    : statement* EOF
    ;

statement
    : sensorDecl        // sensor 
    | objDecl           // defObj 
    | estadoDecl        // variable = estado sensor;
    | ifStmt            // if variable > numero encender sensor;
    ;

sensorDecl
    : SENSOR ID PYC
    ;

objDecl
    : DEFOBJ ID PYC
    ;

estadoDecl
    : ID IGUAL ESTADO ID PYC
    ;

ifStmt
    : IF ID op NUMERO ENCENDER ID PYC
    ;

op
    : MAYOR
    | MENOR
    ;

//  Tokens del Lexer
SENSOR    : 'sensor';
DEFOBJ    : 'defObj';
ESTADO    : 'estado';
IF        : 'if';
ENCENDER  : 'encender';

MAYOR     : '>';
MENOR     : '<';
IGUAL     : '=';
PYC       : ';';

NUMERO    : [0-9]+;
ID        : [a-zA-Z_][a-zA-Z_0-9]*;
COMMENT   : '//' ~[\r\n]* -> skip;
WS        : [ \t\r\n]+ -> skip;

