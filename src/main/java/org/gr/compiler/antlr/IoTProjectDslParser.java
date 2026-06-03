// Generated from grammar/IoTProjectDsl.g4 by ANTLR 4.13.1
package org.gr.compiler.antlr;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class IoTProjectDslParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SENSOR=1, DEFOBJ=2, ESTADO=3, IF=4, ENCENDER=5, MAYOR=6, MENOR=7, IGUAL=8, 
		PYC=9, NUMERO=10, ID=11, COMMENT=12, WS=13;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_sensorDecl = 2, RULE_objDecl = 3, 
		RULE_estadoDecl = 4, RULE_ifStmt = 5, RULE_op = 6;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "sensorDecl", "objDecl", "estadoDecl", "ifStmt", 
			"op"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'sensor'", "'defObj'", "'estado'", "'if'", "'encender'", "'>'", 
			"'<'", "'='", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "SENSOR", "DEFOBJ", "ESTADO", "IF", "ENCENDER", "MAYOR", "MENOR", 
			"IGUAL", "PYC", "NUMERO", "ID", "COMMENT", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "IoTProjectDsl.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public IoTProjectDslParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(IoTProjectDslParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitProgram(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(17);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2070L) != 0)) {
				{
				{
				setState(14);
				statement();
				}
				}
				setState(19);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(20);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public SensorDeclContext sensorDecl() {
			return getRuleContext(SensorDeclContext.class,0);
		}
		public ObjDeclContext objDecl() {
			return getRuleContext(ObjDeclContext.class,0);
		}
		public EstadoDeclContext estadoDecl() {
			return getRuleContext(EstadoDeclContext.class,0);
		}
		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitStatement(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(26);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case SENSOR:
				enterOuterAlt(_localctx, 1);
				{
				setState(22);
				sensorDecl();
				}
				break;
			case DEFOBJ:
				enterOuterAlt(_localctx, 2);
				{
				setState(23);
				objDecl();
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 3);
				{
				setState(24);
				estadoDecl();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 4);
				{
				setState(25);
				ifStmt();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SensorDeclContext extends ParserRuleContext {
		public TerminalNode SENSOR() { return getToken(IoTProjectDslParser.SENSOR, 0); }
		public TerminalNode ID() { return getToken(IoTProjectDslParser.ID, 0); }
		public TerminalNode PYC() { return getToken(IoTProjectDslParser.PYC, 0); }
		public SensorDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sensorDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterSensorDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitSensorDecl(this);
		}
	}

	public final SensorDeclContext sensorDecl() throws RecognitionException {
		SensorDeclContext _localctx = new SensorDeclContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_sensorDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			match(SENSOR);
			setState(29);
			match(ID);
			setState(30);
			match(PYC);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjDeclContext extends ParserRuleContext {
		public TerminalNode DEFOBJ() { return getToken(IoTProjectDslParser.DEFOBJ, 0); }
		public TerminalNode ID() { return getToken(IoTProjectDslParser.ID, 0); }
		public TerminalNode PYC() { return getToken(IoTProjectDslParser.PYC, 0); }
		public ObjDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterObjDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitObjDecl(this);
		}
	}

	public final ObjDeclContext objDecl() throws RecognitionException {
		ObjDeclContext _localctx = new ObjDeclContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_objDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(32);
			match(DEFOBJ);
			setState(33);
			match(ID);
			setState(34);
			match(PYC);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EstadoDeclContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(IoTProjectDslParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(IoTProjectDslParser.ID, i);
		}
		public TerminalNode IGUAL() { return getToken(IoTProjectDslParser.IGUAL, 0); }
		public TerminalNode ESTADO() { return getToken(IoTProjectDslParser.ESTADO, 0); }
		public TerminalNode PYC() { return getToken(IoTProjectDslParser.PYC, 0); }
		public EstadoDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_estadoDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterEstadoDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitEstadoDecl(this);
		}
	}

	public final EstadoDeclContext estadoDecl() throws RecognitionException {
		EstadoDeclContext _localctx = new EstadoDeclContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_estadoDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(36);
			match(ID);
			setState(37);
			match(IGUAL);
			setState(38);
			match(ESTADO);
			setState(39);
			match(ID);
			setState(40);
			match(PYC);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStmtContext extends ParserRuleContext {
		public TerminalNode IF() { return getToken(IoTProjectDslParser.IF, 0); }
		public List<TerminalNode> ID() { return getTokens(IoTProjectDslParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(IoTProjectDslParser.ID, i);
		}
		public OpContext op() {
			return getRuleContext(OpContext.class,0);
		}
		public TerminalNode NUMERO() { return getToken(IoTProjectDslParser.NUMERO, 0); }
		public TerminalNode ENCENDER() { return getToken(IoTProjectDslParser.ENCENDER, 0); }
		public TerminalNode PYC() { return getToken(IoTProjectDslParser.PYC, 0); }
		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterIfStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitIfStmt(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_ifStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(42);
			match(IF);
			setState(43);
			match(ID);
			setState(44);
			op();
			setState(45);
			match(NUMERO);
			setState(46);
			match(ENCENDER);
			setState(47);
			match(ID);
			setState(48);
			match(PYC);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OpContext extends ParserRuleContext {
		public TerminalNode MAYOR() { return getToken(IoTProjectDslParser.MAYOR, 0); }
		public TerminalNode MENOR() { return getToken(IoTProjectDslParser.MENOR, 0); }
		public OpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_op; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).enterOp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof IoTProjectDslListener ) ((IoTProjectDslListener)listener).exitOp(this);
		}
	}

	public final OpContext op() throws RecognitionException {
		OpContext _localctx = new OpContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_op);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(50);
			_la = _input.LA(1);
			if ( !(_la==MAYOR || _la==MENOR) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\r5\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0001\u0000\u0005\u0000\u0010"+
		"\b\u0000\n\u0000\f\u0000\u0013\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u001b\b\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0000\u0000\u0007\u0000\u0002\u0004\u0006\b\n\f\u0000\u0001\u0001\u0000"+
		"\u0006\u00071\u0000\u0011\u0001\u0000\u0000\u0000\u0002\u001a\u0001\u0000"+
		"\u0000\u0000\u0004\u001c\u0001\u0000\u0000\u0000\u0006 \u0001\u0000\u0000"+
		"\u0000\b$\u0001\u0000\u0000\u0000\n*\u0001\u0000\u0000\u0000\f2\u0001"+
		"\u0000\u0000\u0000\u000e\u0010\u0003\u0002\u0001\u0000\u000f\u000e\u0001"+
		"\u0000\u0000\u0000\u0010\u0013\u0001\u0000\u0000\u0000\u0011\u000f\u0001"+
		"\u0000\u0000\u0000\u0011\u0012\u0001\u0000\u0000\u0000\u0012\u0014\u0001"+
		"\u0000\u0000\u0000\u0013\u0011\u0001\u0000\u0000\u0000\u0014\u0015\u0005"+
		"\u0000\u0000\u0001\u0015\u0001\u0001\u0000\u0000\u0000\u0016\u001b\u0003"+
		"\u0004\u0002\u0000\u0017\u001b\u0003\u0006\u0003\u0000\u0018\u001b\u0003"+
		"\b\u0004\u0000\u0019\u001b\u0003\n\u0005\u0000\u001a\u0016\u0001\u0000"+
		"\u0000\u0000\u001a\u0017\u0001\u0000\u0000\u0000\u001a\u0018\u0001\u0000"+
		"\u0000\u0000\u001a\u0019\u0001\u0000\u0000\u0000\u001b\u0003\u0001\u0000"+
		"\u0000\u0000\u001c\u001d\u0005\u0001\u0000\u0000\u001d\u001e\u0005\u000b"+
		"\u0000\u0000\u001e\u001f\u0005\t\u0000\u0000\u001f\u0005\u0001\u0000\u0000"+
		"\u0000 !\u0005\u0002\u0000\u0000!\"\u0005\u000b\u0000\u0000\"#\u0005\t"+
		"\u0000\u0000#\u0007\u0001\u0000\u0000\u0000$%\u0005\u000b\u0000\u0000"+
		"%&\u0005\b\u0000\u0000&\'\u0005\u0003\u0000\u0000\'(\u0005\u000b\u0000"+
		"\u0000()\u0005\t\u0000\u0000)\t\u0001\u0000\u0000\u0000*+\u0005\u0004"+
		"\u0000\u0000+,\u0005\u000b\u0000\u0000,-\u0003\f\u0006\u0000-.\u0005\n"+
		"\u0000\u0000./\u0005\u0005\u0000\u0000/0\u0005\u000b\u0000\u000001\u0005"+
		"\t\u0000\u00001\u000b\u0001\u0000\u0000\u000023\u0007\u0000\u0000\u0000"+
		"3\r\u0001\u0000\u0000\u0000\u0002\u0011\u001a";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}