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
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Subtraction;
import picasso.parser.language.expressions.Division;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.DivideToken;
import picasso.parser.tokens.operations.MinusToken;

public class DivisionTests {
	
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
	public void testDivisionEvaluation() {
		Division myTree = new Division(new X(), new Y());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 1));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(0.5, 1));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1, 1));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(1, -1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(-0.5, -0.5));

		double[] tests = { -0.5, -.005, .005, 0.5 };

		for (double testVal : tests) {
			double divideTestVal = testVal / testVal;
			assertEquals(new RGBColor(divideTestVal, divideTestVal, divideTestVal), myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	public void divideFunctionTests() {
		ExpressionTreeNode a = parser.makeExpression("x / y");
		assertEquals(new Division(new X(), new Y()), a);

		ExpressionTreeNode b = parser.makeExpression("y / x");
		assertEquals(new Division(new Y(), new X()), b);
		
		ExpressionTreeNode c = parser.makeExpression("ceil( x / y )");
		assertEquals(new Ceil(new Division(new X(), new Y())), c);
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode divide = new Division(new X(), new Y());
		ExpressionTreeNode divideSame = new Division(new X(), new Y());
		ExpressionTreeNode divideDifferent = new Division(new Y(), new Y());

		assertEquals(divide, divide);
		assertEquals(divideSame, divide);

		assertNotEquals(divide, divideDifferent);
		assertNotEquals(divideDifferent, divideSame);

		assertNotEquals(divide, new Ceil(new X()));
		assertNotEquals(divideDifferent, new Addition(new X(), new Y()));
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "x/y";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new DivideToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
	}

}
