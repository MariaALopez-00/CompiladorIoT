// Generated from c:/Users/maria/OneDrive/Ing en Sistemas/3er Semestre/Compiladores/Proyecto final/Lenguaje-IoT/proyecto compiladores/grammar/IoTProjectDsl.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class IoTProjectDslLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		SENSOR=1, DEFOBJ=2, ESTADO=3, IF=4, ENCENDER=5, MAYOR=6, MENOR=7, IGUAL=8, 
		PYC=9, NUMERO=10, ID=11, COMMENT=12, WS=13;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"SENSOR", "DEFOBJ", "ESTADO", "IF", "ENCENDER", "MAYOR", "MENOR", "IGUAL", 
			"PYC", "NUMERO", "ID", "COMMENT", "WS"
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


	public IoTProjectDslLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "IoTProjectDsl.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\rb\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0001\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\b\u0001\b\u0001\t\u0004\tF\b\t\u000b\t\f\tG\u0001\n\u0001\n\u0005\nL"+
		"\b\n\n\n\f\nO\t\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005"+
		"\u000bU\b\u000b\n\u000b\f\u000bX\t\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\f\u0004\f]\b\f\u000b\f\f\f^\u0001\f\u0001\f\u0000\u0000\r\u0001\u0001"+
		"\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f"+
		"\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u0001\u0000\u0005\u0001"+
		"\u000009\u0003\u0000AZ__az\u0004\u000009AZ__az\u0002\u0000\n\n\r\r\u0003"+
		"\u0000\t\n\r\r  e\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001"+
		"\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001"+
		"\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000"+
		"\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000"+
		"\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000"+
		"\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000"+
		"\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0001\u001b\u0001\u0000\u0000"+
		"\u0000\u0003\"\u0001\u0000\u0000\u0000\u0005)\u0001\u0000\u0000\u0000"+
		"\u00070\u0001\u0000\u0000\u0000\t3\u0001\u0000\u0000\u0000\u000b<\u0001"+
		"\u0000\u0000\u0000\r>\u0001\u0000\u0000\u0000\u000f@\u0001\u0000\u0000"+
		"\u0000\u0011B\u0001\u0000\u0000\u0000\u0013E\u0001\u0000\u0000\u0000\u0015"+
		"I\u0001\u0000\u0000\u0000\u0017P\u0001\u0000\u0000\u0000\u0019\\\u0001"+
		"\u0000\u0000\u0000\u001b\u001c\u0005s\u0000\u0000\u001c\u001d\u0005e\u0000"+
		"\u0000\u001d\u001e\u0005n\u0000\u0000\u001e\u001f\u0005s\u0000\u0000\u001f"+
		" \u0005o\u0000\u0000 !\u0005r\u0000\u0000!\u0002\u0001\u0000\u0000\u0000"+
		"\"#\u0005d\u0000\u0000#$\u0005e\u0000\u0000$%\u0005f\u0000\u0000%&\u0005"+
		"O\u0000\u0000&\'\u0005b\u0000\u0000\'(\u0005j\u0000\u0000(\u0004\u0001"+
		"\u0000\u0000\u0000)*\u0005e\u0000\u0000*+\u0005s\u0000\u0000+,\u0005t"+
		"\u0000\u0000,-\u0005a\u0000\u0000-.\u0005d\u0000\u0000./\u0005o\u0000"+
		"\u0000/\u0006\u0001\u0000\u0000\u000001\u0005i\u0000\u000012\u0005f\u0000"+
		"\u00002\b\u0001\u0000\u0000\u000034\u0005e\u0000\u000045\u0005n\u0000"+
		"\u000056\u0005c\u0000\u000067\u0005e\u0000\u000078\u0005n\u0000\u0000"+
		"89\u0005d\u0000\u00009:\u0005e\u0000\u0000:;\u0005r\u0000\u0000;\n\u0001"+
		"\u0000\u0000\u0000<=\u0005>\u0000\u0000=\f\u0001\u0000\u0000\u0000>?\u0005"+
		"<\u0000\u0000?\u000e\u0001\u0000\u0000\u0000@A\u0005=\u0000\u0000A\u0010"+
		"\u0001\u0000\u0000\u0000BC\u0005;\u0000\u0000C\u0012\u0001\u0000\u0000"+
		"\u0000DF\u0007\u0000\u0000\u0000ED\u0001\u0000\u0000\u0000FG\u0001\u0000"+
		"\u0000\u0000GE\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000H\u0014"+
		"\u0001\u0000\u0000\u0000IM\u0007\u0001\u0000\u0000JL\u0007\u0002\u0000"+
		"\u0000KJ\u0001\u0000\u0000\u0000LO\u0001\u0000\u0000\u0000MK\u0001\u0000"+
		"\u0000\u0000MN\u0001\u0000\u0000\u0000N\u0016\u0001\u0000\u0000\u0000"+
		"OM\u0001\u0000\u0000\u0000PQ\u0005/\u0000\u0000QR\u0005/\u0000\u0000R"+
		"V\u0001\u0000\u0000\u0000SU\b\u0003\u0000\u0000TS\u0001\u0000\u0000\u0000"+
		"UX\u0001\u0000\u0000\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000"+
		"\u0000WY\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000YZ\u0006\u000b"+
		"\u0000\u0000Z\u0018\u0001\u0000\u0000\u0000[]\u0007\u0004\u0000\u0000"+
		"\\[\u0001\u0000\u0000\u0000]^\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000"+
		"\u0000^_\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000\u0000`a\u0006\f\u0000"+
		"\u0000a\u001a\u0001\u0000\u0000\u0000\u0005\u0000GMV^\u0001\u0006\u0000"+
		"\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}