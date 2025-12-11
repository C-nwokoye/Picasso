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
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.RgbToYCrCb;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.RgbToYCrCbToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Ethan Tai
 */
class RgbTests{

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
	public void testRbgEvaluation() {
		RgbToYCrCb myTree = new RgbToYCrCb(new X());
		// some straightforward tests
		assertNotEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 0));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0,0));
		assertNotEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1,-1));
		assertNotEquals(new RGBColor(-1, -1, -1), myTree.evaluate(-1, 0));
		assertNotEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, 1));
		assertNotEquals(new RGBColor(1, 1, 1), myTree.evaluate(1, 0));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 1));
		
	}

	@Test
	public void RbgFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("rgbToYCrCb(x)");
		assertEquals(new RgbToYCrCb(new X()), e);

		e = parser.makeExpression("rgbToYCrCb( x + y )");
		assertEquals(new RgbToYCrCb(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode rgb = new RgbToYCrCb(new Y());
		assertEquals("RgbToYCrCb(y)", rgb.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode rgb = new RgbToYCrCb(new Y());
		ExpressionTreeNode rgbSame = new RgbToYCrCb(new Y());
		ExpressionTreeNode rgbDifferent = new RgbToYCrCb(new X());

		assertEquals(rgb, rgb);
		assertEquals(rgbSame, rgb);

		assertNotEquals(rgb, rgbDifferent);
		assertNotEquals(rgbDifferent, rgbSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "rgbToYCrCb(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new RgbToYCrCbToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}

