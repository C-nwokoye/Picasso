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
import picasso.parser.language.expressions.Modulo;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.operations.ModToken;

public class ModTests {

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
	public void testModEvaluation() {
		Modulo myTree = new Modulo(new X(), new Y());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 1));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(0.5, 1));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(-1, 1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(5, 2));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(-4, 2));

		double[] tests = { -0.5, -.005, .005, 0.5 };

		for (double testVal : tests) {
			double modTestVal = testVal % testVal;
			assertEquals(new RGBColor(modTestVal, modTestVal, modTestVal), myTree.evaluate(testVal, testVal));
		}
	}
	
	@Test
	public void moduloFunctionTests() {
		ExpressionTreeNode a = parser.makeExpression("x % y");
		assertEquals(new Modulo(new X(), new Y()), a);

		ExpressionTreeNode b = parser.makeExpression("y % x");
		assertEquals(new Modulo(new Y(), new X()), b);
		
		ExpressionTreeNode c = parser.makeExpression("ceil( x % y )");
		assertEquals(new Ceil(new Modulo(new X(), new Y())), c);
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode mod = new Modulo(new X(), new Y());
		ExpressionTreeNode modSame = new Modulo(new X(), new Y());
		ExpressionTreeNode modDifferent = new Modulo(new Y(), new Y());

		assertEquals(mod, mod);
		assertEquals(modSame, mod);

		assertNotEquals(mod, modDifferent);
		assertNotEquals(modDifferent, modSame);

		assertNotEquals(mod, new Ceil(new X()));
		assertNotEquals(modDifferent, new Addition(new X(), new Y()));
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "x%y";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new ModToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
	}
	
}
