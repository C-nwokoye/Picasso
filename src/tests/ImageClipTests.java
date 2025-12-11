package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.io.FileNotFoundException;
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
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.StringImageToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.ImageClipToken;
import picasso.parser.tokens.operations.PlusToken;

public class ImageClipTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private static ImageClip imgC1;
	private static ImageClip imgC2;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
		imgC1 = new ImageClip(new StringImage("foo.jpg"), new Addition(new X(), new X()), new Y());
		imgC2 = new ImageClip(new StringImage("vortex.jpg"), new Ceil(new X()), new Y());
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void testEquals() throws FileNotFoundException {
		ImageClip clone = imgC1;

		assertNotEquals(imgC1, imgC2);
		assertNotEquals(imgC2, imgC1);
		assertEquals(clone, imgC1);
	}
	
	@Test
	public void ImageClipFunctionTests() {		
		
		ExpressionTreeNode e = parser.makeExpression("imageClip(\"bigT.jpg\" x, y )");
		try {
		assertEquals(new ImageClip(new StringImage("bigT.jpg"), new X(), new Y()), e);
		} catch (FileNotFoundException a) {
			a.printStackTrace();
		}

		e = parser.makeExpression("imageClip(\"galaxy.png\" x + y, y ^ y )");
		try {
		assertEquals(new ImageClip(new StringImage("galaxy.png"), new Addition(new X(), new Y()), new Exponentiate(new Y(), new Y())), e);
		} catch (FileNotFoundException a) {
			a.printStackTrace();
		}
	}
	
	@Test
	public void testToString() {
		assertEquals(imgC1.toString(), "ImageClip('foo.jpg', Clamp(x+x), Clamp(y))");
		assertEquals(imgC2.toString(), "ImageClip('vortex.jpg', Clamp(Ceil(x)), Clamp(y))");

	}
	
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "imageClip(\"foo.jpg\",x+x,y)";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new ImageClipToken(), tokens.get(0));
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
	
}
