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
import picasso.parser.language.expressions.Cos;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.CosToken;

/**
 * This organization doesn't take advantage of the @BeforeEach set up step, but
 * it may be easier to think about the tests this way. (Duplicates some tests
 * from other JUnit Test Classes.)
 * 
 * @author Sara Sprenkle
 */
class CosTests {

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
	public void testCosEvaluation() {
		Cos myTree = new Cos(new X());
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(Math.PI/2, Math.PI/2));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(-Math.PI/2, 3*(Math.PI/2)));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(Math.toRadians(180.00), 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(Math.toRadians(-180.00), 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, 2*Math.PI));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(2*Math.PI, 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(0, 0));
		
	}

	@Test
	public void cosFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("cos( x )");
		assertEquals(new Cos(new X()), e);

		e = parser.makeExpression("cos( x + y )");
		assertEquals(new Cos(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode cos = new Cos(new Y());
		assertEquals("Cos(y)", cos.toString());
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode cos = new Cos(new Y());
		ExpressionTreeNode cosSame = new Cos(new Y());
		ExpressionTreeNode cosDifferent = new Cos(new X());

		assertEquals(cos, cos);
		assertEquals(cosSame, cos);

		assertNotEquals(cos, cosDifferent);
		assertNotEquals(cosDifferent, cosSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "cos(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new CosToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}

}
