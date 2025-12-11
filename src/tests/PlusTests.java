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
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Subtraction;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.functions.CeilToken;
import picasso.parser.tokens.operations.PlusToken;





public class PlusTests {
	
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
	public void testPlusEvaluation() {
		Addition myTree = new Addition(new X(), new Y());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(1, -1));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(0, 0.5));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(0.5, 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-0.5, -0.5));


		// test the ints; remember that y's value doesn't matter

		double[] tests = { -0.5, -.005, .005, 0.5 };

		for (double testVal : tests) {
			double plusTestVal = testVal + testVal;
			assertEquals(new RGBColor(plusTestVal, plusTestVal, plusTestVal), myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	public void plusFunctionTests() {
		ExpressionTreeNode a = parser.makeExpression("x + y");
		assertEquals(new Addition(new X(), new Y()), a);

		ExpressionTreeNode b = parser.makeExpression("y + x");
		assertEquals(new Addition(new Y(), new X()), b);
		
		ExpressionTreeNode c = parser.makeExpression("floor( x + y )");
		assertEquals(new Floor(new Addition(new X(), new Y())), c);
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode plus = new Addition(new X(), new Y());
		ExpressionTreeNode plusSame = new Addition(new X(), new Y());
		ExpressionTreeNode plusDifferent = new Addition(new Y(), new Y());

		assertEquals(plus, plus);
		assertEquals(plusSame, plus);

		assertNotEquals(plus, plusDifferent);
		assertNotEquals(plusDifferent, plusSame);

		assertNotEquals(plus, new Subtraction(new X(), new Y()));
	}
	
	// some more tests
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "x+y";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new PlusToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
	}

}
