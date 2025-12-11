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
import picasso.parser.language.expressions.YCrCbToRGB;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.YCrCbToRGBToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Ethan Tai
 */
class YCrCbToRGBTests{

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
	public void testsYCrCbToRGBEvaluation() {
		YCrCbToRGB myTree = new YCrCbToRGB(new X());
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
	public void YCrCbToRGBFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("yCrCbToRGB(x)");
		assertEquals(new YCrCbToRGB(new X()), e);

		e = parser.makeExpression("yCrCbToRGB( x + y )");
		assertEquals(new YCrCbToRGB(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode ycrc2rgbr = new YCrCbToRGB(new Y());
		assertEquals("YCrCbToRGB(y)", ycrc2rgbr.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode ycrc2rgbr = new YCrCbToRGB(new Y());
		ExpressionTreeNode ycrc2rgbrSame = new YCrCbToRGB(new Y());
		ExpressionTreeNode ycrc2rgbrDifferent = new YCrCbToRGB(new X());

		assertEquals(ycrc2rgbr, ycrc2rgbr);
		assertEquals(ycrc2rgbrSame, ycrc2rgbr);

		assertNotEquals(ycrc2rgbr, ycrc2rgbrDifferent);
		assertNotEquals(ycrc2rgbrDifferent, ycrc2rgbrSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "yCrCbToRGB(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new YCrCbToRGBToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
