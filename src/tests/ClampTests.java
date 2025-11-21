package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.Clamp;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ClampToken;

public class ClampTests {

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
		ExpressionTreeNode clamp = new Clamp(new Y());
		assertEquals("Clamp(y)", clamp.toString());
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "clamp(x)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ClampToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new IdentifierToken("x"), tokens.get(2));
		assertEquals(new RightParenToken(), tokens.get(3));
	}
	
	@Test
	public void testClampBelowMinimum() {
	    Clamp clamp = new Clamp(new X());
	    RGBColor result = clamp.evaluate(-2, 0);
	    assertEquals(-1, result.getRed(), 0.001);
	    assertEquals(-1, result.getGreen(), 0.001);
	    assertEquals(-1, result.getBlue(), 0.001);
	}

	@Test
	public void testClampAboveMaximum() {
	    Clamp clamp = new Clamp(new X());
	    RGBColor result = clamp.evaluate(2, 0);
	    assertEquals(1, result.getRed(), 0.001);
	    assertEquals(1, result.getGreen(), 0.001);
	    assertEquals(1, result.getBlue(), 0.001);
	}

	@Test
	public void testClampNormal() {
	    Clamp clamp = new Clamp(new X());
	    RGBColor result = clamp.evaluate(0.5, 0);
	    assertEquals(0.5, result.getRed(), 0.001);
	    assertEquals(0.5, result.getGreen(), 0.001);
	    assertEquals(0.5, result.getBlue(), 0.001);
	}

	@Test
	public void testClampEdgeCases() {
	    Clamp clamp = new Clamp(new X());
	    
	    RGBColor resultMin = clamp.evaluate(-1, 0);
	    assertEquals(-1, resultMin.getRed(), 0.001);
	    
	    RGBColor resultMax = clamp.evaluate(1, 0);
	    assertEquals(1, resultMax.getRed(), 0.001);
	}

	@Test
	public void testParserExpression() {
	    // Generates and checks expression
	    String expression = "clamp(x)";
	    ExpressionTreeNode node = parser.makeExpression(expression);
	    
	    RGBColor result = node.evaluate(2, 0);
	    assertEquals(1, result.getRed(), 0.001);
	}
}
