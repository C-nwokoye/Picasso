/*
/**
 * 
 */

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
import picasso.parser.language.expressions.Abs;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AbsToken;
import picasso.parser.tokens.functions.FloorToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Israel Mikkelson
 */
class AbsTest {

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
	public void testAbsEvaluation() {
		Abs myTree = new Abs(new X());

		// some straightforward tests
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(-1, 1));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 1));
		assertEquals(new RGBColor(0.5, 0.5, 0.5), myTree.evaluate(-0.5, 0));
	}

	// todo
	@Test
	public void absFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("abs( x )");
		assertEquals(new Abs(new X()), e);

		e = parser.makeExpression("abs( x + y )");
		assertEquals(new Abs(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode abs = new Abs(new Y());
		assertEquals("Abs(y)", abs.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode abs = new Abs(new Y());
		ExpressionTreeNode absSame = new Abs(new Y());
		ExpressionTreeNode absDifferent = new Abs(new X());
		ExpressionTreeNode floor = new Floor(new Y());

		assertEquals(abs, abs);
		assertEquals(absSame, abs);

		assertNotEquals(abs, absDifferent);
		assertNotEquals(absDifferent, abs);
		
		assertNotEquals(abs, floor);
		assertNotEquals(floor, abs);

		// should have some more tests, e.g., that another unary function doesn't equal
		// Floor
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "abs(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new AbsToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}


	
	
}