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
import picasso.parser.language.expressions.Exponentiate;
import picasso.parser.language.expressions.PerlinBW;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.PerlinBWToken;
import picasso.parser.tokens.functions.PerlinColorToken;

public class PerlinColorTests {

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
	public void perlinColorFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("perlinColor( x, y )");
		assertEquals(new PerlinColor(new X(), new Y()), e);

		e = parser.makeExpression("perlinColor( x + y, y ^ y )");
		assertEquals(new PerlinColor(new Addition(new X(), new Y()), new Exponentiate(new Y(), new Y())), e);
	}

	@Test
	public void testToString() {
		ExpressionTreeNode perlinColor = new PerlinColor(new X(), new Y());
		assertEquals("PerlinColor(x, y)", perlinColor.toString());
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode pColor = new PerlinColor(new X(), new Y());
		ExpressionTreeNode pColorSame = new PerlinColor(new X(), new Y());
		ExpressionTreeNode pColorDifferent = new PerlinColor(new Y(), new Y());

		assertEquals(pColor, pColor);
		assertEquals(pColorSame, pColor);

		assertNotEquals(pColor, pColorDifferent);
		assertNotEquals(pColorDifferent, pColorSame);

		assertNotEquals(pColor, new Ceil(new X()));
		assertNotEquals(pColorDifferent, new Addition(new X(), new Y()));
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "perlinColor(x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new PerlinColorToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("y"), tokens.get(4));
		assertEquals(new RightParenToken(), tokens.get(5));
	}
	
}
