// Generated from grammar/IoTProjectDsl.g4 by ANTLR 4.13.1
package org.gr.compiler.antlr;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link IoTProjectDslParser}.
 */
public interface IoTProjectDslListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(IoTProjectDslParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(IoTProjectDslParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(IoTProjectDslParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(IoTProjectDslParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#sensorDecl}.
	 * @param ctx the parse tree
	 */
	void enterSensorDecl(IoTProjectDslParser.SensorDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#sensorDecl}.
	 * @param ctx the parse tree
	 */
	void exitSensorDecl(IoTProjectDslParser.SensorDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#objDecl}.
	 * @param ctx the parse tree
	 */
	void enterObjDecl(IoTProjectDslParser.ObjDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#objDecl}.
	 * @param ctx the parse tree
	 */
	void exitObjDecl(IoTProjectDslParser.ObjDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#estadoDecl}.
	 * @param ctx the parse tree
	 */
	void enterEstadoDecl(IoTProjectDslParser.EstadoDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#estadoDecl}.
	 * @param ctx the parse tree
	 */
	void exitEstadoDecl(IoTProjectDslParser.EstadoDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(IoTProjectDslParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(IoTProjectDslParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link IoTProjectDslParser#op}.
	 * @param ctx the parse tree
	 */
	void enterOp(IoTProjectDslParser.OpContext ctx);
	/**
	 * Exit a parse tree produced by {@link IoTProjectDslParser#op}.
	 * @param ctx the parse tree
	 */
	void exitOp(IoTProjectDslParser.OpContext ctx);
}