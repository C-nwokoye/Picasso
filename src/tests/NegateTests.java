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
import picasso.parser.language.expressions.Negation;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.NegateToken;

public class NegateTests {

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
	public void testNegateEvaluation() {
		Negation myTree = new Negation(new X());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 1));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(-0.5, 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(1, 2));

		double[] tests = { -0.5, -.005, .005, 0.5 };

		for (double testVal : tests) {
			double negTestVal = -testVal;
			assertEquals(new RGBColor(negTestVal, negTestVal, negTestVal), myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	public void negateFunctionTests() {
		ExpressionTreeNode a = parser.makeExpression("!x");
		assertEquals(new Negation(new X()), a);

		ExpressionTreeNode b = parser.makeExpression("!y");
		assertEquals(new Negation(new Y()), b);
		
		ExpressionTreeNode c = parser.makeExpression("ceil( !x )");
		assertEquals(new Ceil(new Negation(new X())), c);
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode neg = new Negation(new X());
		ExpressionTreeNode negSame = new Negation(new X());
		ExpressionTreeNode negDifferent = new Negation(new Y());

		assertEquals(neg, neg);
		assertEquals(negSame, neg);

		assertNotEquals(neg, negDifferent);
		assertNotEquals(negDifferent, negSame);

		assertNotEquals(neg, new Ceil(new X()));
		assertNotEquals(negDifferent, new Addition(new X(), new Y()));
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "!x";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new NegateToken(), tokens.get(0));
		assertEquals(new IdentifierToken("x"), tokens.get(1));
	}
	
}
