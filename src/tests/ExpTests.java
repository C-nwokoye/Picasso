package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Exp;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ExpToken;

public class ExpTests {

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
	public void testExpEvaluation() {
		Exp myTree = new Exp(new X());
		// some straightforward tests
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, Math.PI/2));
		assertEquals(new RGBColor(1/Math.E, 1/Math.E, 1/Math.E), myTree.evaluate(-1, 0));
		assertEquals(new RGBColor(Math.E, Math.E, Math.E), myTree.evaluate(1, 5));
		
	}

	@Test
	public void expFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("exp( x )");
		assertEquals(new Exp(new X()), e);

		e = parser.makeExpression("exp( x + y )");
		assertEquals(new Exp(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testToString() {
		ExpressionTreeNode exp = new Exp(new Y());
		assertEquals("Exp(y)", exp.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode exp = new Exp(new Y());
		ExpressionTreeNode expSame = new Exp(new Y());
		ExpressionTreeNode expDifferent = new Exp(new X());

		assertEquals(exp, exp);
		assertEquals(expSame, exp);

		assertNotEquals(exp, expDifferent);
		assertNotEquals(expDifferent, expSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "exp(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ExpToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
	
}
