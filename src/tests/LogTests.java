package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Log;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.LogToken;

public class LogTests {
	
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void testLogEvaluation() {
		Log myTree = new Log(new X());
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(1, 0));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(-1, 3*(Math.PI/2)));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1/Math.E, 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(1/Math.E, 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(Math.E, 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(-Math.E, 0));
	}
	
	@Test
	public void logFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("log( x )");
		assertEquals(new Log(new X()), e);

		e = parser.makeExpression("log( x + y )");
		assertEquals(new Log(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode log = new Log(new Y());
		assertEquals("Log(y)", log.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode log = new Log(new Y());
		ExpressionTreeNode logSame = new Log(new Y());
		ExpressionTreeNode logDifferent = new Log(new X());

		assertEquals(log, log);
		assertEquals(logSame, log);

		assertNotEquals(log, logDifferent);
		assertNotEquals(logDifferent, logSame);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "log(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new LogToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
