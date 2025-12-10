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
import picasso.parser.language.expressions.Sin;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Cos;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.CosToken;
import picasso.parser.tokens.functions.SinToken;

public class SinTests {
	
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
	public void testSinEvaluation() {
		Sin myTree = new Sin(new X());
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, Math.PI/2));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(Math.PI, 3*(Math.PI/2)));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(Math.toRadians(270.00), 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(Math.toRadians(-90.00), 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate((Math.PI/2), 2*Math.PI));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));

	}
	
	@Test
	public void sinFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("sin( x )");
		assertEquals(new Sin(new X()), e);

		e = parser.makeExpression("cos( x + y )");
		assertEquals(new Cos(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode sin = new Sin(new Y());
		assertEquals("Sin(y)", sin.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode sin = new Sin(new Y());
		ExpressionTreeNode sinSame = new Sin(new Y());
		ExpressionTreeNode sinDifferent = new Sin(new X());

		assertEquals(sin, sin);
		assertEquals(sinSame, sin);

		assertNotEquals(sin, sinDifferent);
		assertNotEquals(sinDifferent, sinSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "sin(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new SinToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
}
