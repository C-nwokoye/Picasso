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
import picasso.parser.language.expressions.Atan;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AtanToken;


public class AtanTests {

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
	public void testAtanEvaluation() {
		Atan myTree = new Atan(new X());
		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(Math.PI/4, Math.PI/4, Math.PI/4), myTree.evaluate(1, 0));
		assertEquals(new RGBColor(-Math.PI/4, -Math.PI/4, -Math.PI/4), myTree.evaluate(-1, 0));
		
	}
	
	@Test
	public void atanFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("atan( x )");
		assertEquals(new Atan(new X()), e);

		e = parser.makeExpression("atan( x + y )");
		assertEquals(new Atan(new Addition(new X(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode atan = new Atan(new Y());
		assertEquals("Atan(y)", atan.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode atan = new Atan(new Y());
		ExpressionTreeNode atanSame = new Atan(new Y());
		ExpressionTreeNode atanDifferent = new Atan(new X());

		assertEquals(atan, atan);
		assertEquals(atanSame, atan);

		assertNotEquals(atan, atanDifferent);
		assertNotEquals(atanDifferent, atanSame);
	}

	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "atan(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new AtanToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
}
