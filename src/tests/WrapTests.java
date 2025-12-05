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
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Wrap;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.WrapToken;

public class WrapTests {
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
	public void testToString() {
		ExpressionTreeNode wrap = new Wrap(new Y());
		assertEquals("Wrap(y)", wrap.toString());
	}
	
	@Test
	public void wrapFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("wrap( y )");
		assertEquals(new Wrap(new Y()), e);
		
		e = parser.makeExpression("wrap( x + y )");
		assertEquals(new Wrap(new Addition(new X(), new Y())), e);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "wrap(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new WrapToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode wrap = new Wrap(new Y());
		ExpressionTreeNode wrapSame = new Wrap(new Y());
		ExpressionTreeNode wrapDifferent = new Wrap(new X());
		ExpressionTreeNode floor = new Floor(new Y());

		assertEquals(wrap, wrap);
		assertEquals(wrapSame, wrap);

		assertNotEquals(wrap, wrapDifferent);
		assertNotEquals(wrapDifferent, wrapSame);
		
		assertNotEquals(wrap, floor);
		assertNotEquals(wrapSame, floor);
		assertNotEquals(wrapDifferent, floor);

		// should have some more tests, e.g., that another unary function doesn't equal
		// Floor
	}
	
	@Test
	public void testWrapEvaluation() {
		Wrap myTree = new Wrap(new X());
		// Testing edge cases and base case
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, -1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, -1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(3, -1));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1, -1));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-3, -1));
		assertEquals(new RGBColor(-.999, -.999, -.999), myTree.evaluate(1.001, -1));
		assertEquals(new RGBColor(.999, .999, .999), myTree.evaluate(-1.001, -1));

	}
}
