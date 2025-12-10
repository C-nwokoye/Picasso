package tests;

import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.Exponentiate;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.StringImageToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ImageWrapToken;
import picasso.parser.tokens.operations.PlusToken;

public class ImageWrapTests {
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private static ImageWrap imgW1;
	private static ImageWrap imgW2;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
		imgW1 = new ImageWrap(new StringImage("foo.jpg"), new Addition(new X(), new X()), new Y());
		imgW2 = new ImageWrap(new StringImage("vortex.jpg"), new Ceil(new X()), new Y());
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void testEquals() throws FileNotFoundException {
		ImageWrap clone = imgW1;

		assertNotEquals(imgW1, imgW2);
		assertNotEquals(imgW2, imgW1);
		assertEquals(clone, imgW1);
	}
	
	@Test
	public void ImageWrapFunctionTests() {		
		
		ExpressionTreeNode e = parser.makeExpression("imageWrap(\"bigT.jpg\" x, y )");
		try {
		assertEquals(new ImageWrap(new StringImage("bigT.jpg"), new X(), new Y()), e);
		} catch (FileNotFoundException a) {
			a.printStackTrace();
		}

		e = parser.makeExpression("imageWrap(\"galaxy.png\" x + y, y ^ y )");
		try {
		assertEquals(new ImageWrap(new StringImage("galaxy.png"), new Addition(new X(), new Y()), new Exponentiate(new Y(), new Y())), e);
		} catch (FileNotFoundException a) {
			a.printStackTrace();
		}
	}
	
	@Test
	public void testToString() {
		assertEquals(imgW1.toString(), "ImageWrap('foo.jpg', Wrap(x+x), Wrap(y))");
		assertEquals(imgW2.toString(), "ImageWrap('vortex.jpg', Wrap(Ceil(x)), Wrap(y))");

	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "imageWrap(\"foo.jpg\",x+x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ImageWrapToken(), tokens.get(0));
		assertEquals(new LeftParenToken(), tokens.get(1));
		assertEquals(new StringImageToken("foo.jpg"), tokens.get(2));
		assertEquals(new CommaToken(), tokens.get(3));
		assertEquals(new IdentifierToken("x"), tokens.get(4));
		assertEquals(new PlusToken(), tokens.get(5));
		assertEquals(new IdentifierToken("x"), tokens.get(6));
		assertEquals(new CommaToken(), tokens.get(7));
		assertEquals(new IdentifierToken("y"), tokens.get(8));
		assertEquals(new RightParenToken(), tokens.get(9));
	}
	
	
	
	// we test wrap functionality in the Wrap Function Tests
}
