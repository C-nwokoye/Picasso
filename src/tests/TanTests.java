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
import picasso.parser.language.expressions.Tan;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.TanToken;

public class TanTests {
	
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
	public void testTanEvaluation() {
		Tan myTree = new Tan(new X());
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(Math.PI, 3*(Math.PI/2)));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(Math.toRadians(135.00), 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(Math.toRadians(-45.00), 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(5*Math.PI/4, 2*Math.PI));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(Math.PI/4, 0));		
	}
	
	@Test
	public void tanFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("tan( x )");
		assertEquals(new Tan(new X()), e);

		e = parser.makeExpression("tan( x + y )");
		assertEquals(new Tan(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode tan = new Tan(new Y());
		assertEquals("Tan(y)", tan.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode tan = new Tan(new Y());
		ExpressionTreeNode tanSame = new Tan(new Y());
		ExpressionTreeNode tanDifferent = new Tan(new X());

		assertEquals(tan, tan);
		assertEquals(tanSame, tan);

		assertNotEquals(tan, tanDifferent);
		assertNotEquals(tanDifferent, tanSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "tan(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new TanToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
