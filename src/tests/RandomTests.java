package tests;

import static org.junit.Assert.assertTrue;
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
import picasso.parser.language.expressions.Random;
import picasso.parser.language.expressions.Wrap;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.RandomToken;
import picasso.parser.tokens.functions.WrapToken;

public class RandomTests {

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
		ExpressionTreeNode random = new Random();
		assertEquals("Random()", random.toString());
	}
	
	@Test
	public void randomFunctionTests() {
		ExpressionTreeNode e = parser.makeExpression("random( )");
		assertEquals(new Random(), e);
		
		e = parser.makeExpression("x + random( )");
		assertEquals(new Addition(new X(), new Random()), e);
	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "random()";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new RandomToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new RightParenToken(), tokens.get(2));
	}
	
	@Test
	public void testEquals() {
		ExpressionTreeNode random = new Random();
		ExpressionTreeNode randomDifferent = new Random();
		ExpressionTreeNode wrap = new Wrap(new Y());

		assertEquals(random, randomDifferent);
		assertEquals(randomDifferent, random);
		
		assertNotEquals(random, wrap);
		assertNotEquals(randomDifferent, wrap);
	}
	
	@Test
	public void testRandomReturnsColor() {
		Random myTree = new Random();
		assertTrue(myTree.evaluate(0, 0) instanceof RGBColor);
	}

}
