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
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Exponentiate;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.ExponentiateToken;

public class ExponentiateTests {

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
	public void testExponentiateEvaluation() {
		Exponentiate myTree = new Exponentiate(new X(), new Y());

		// some straightforward tests
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 0));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 1));
		assertEquals(new RGBColor(0.25, 0.25, 0.25), myTree.evaluate(0.5, 2));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 0.5));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(-1, 2));



		double[] tests = { -1, 1, 2 };

		for (double testVal : tests) {
			double exponentiateTestVal = Math.pow(testVal, testVal);
			assertEquals(new RGBColor(exponentiateTestVal, exponentiateTestVal, exponentiateTestVal), myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	public void exponentiateFunctionTests() {
		ExpressionTreeNode a = parser.makeExpression("x ^ y");
		assertEquals(new Exponentiate(new X(), new Y()), a);

		ExpressionTreeNode b = parser.makeExpression("y ^ x");
		assertEquals(new Exponentiate(new Y(), new X()), b);
		
		ExpressionTreeNode c = parser.makeExpression("ceil( x ^ y )");
		assertEquals(new Ceil(new Exponentiate(new X(), new Y())), c);
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode expo = new Exponentiate(new X(), new Y());
		ExpressionTreeNode expoSame = new Exponentiate(new X(), new Y());
		ExpressionTreeNode expoDifferent = new Exponentiate(new Y(), new Y());

		assertEquals(expo, expo);
		assertEquals(expoSame, expo);

		assertNotEquals(expo, expoDifferent);
		assertNotEquals(expoDifferent, expoSame);

		assertNotEquals(expo, new Ceil(new X()));
		assertNotEquals(expoDifferent, new Addition(new X(), new Y()));
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "x^y";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new ExponentiateToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
	}
	
}
