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
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.language.expressions.Subtraction;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.StringImageToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.CommaToken;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.functions.ImageWrapToken;
import picasso.parser.tokens.operations.MinusToken;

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
	public void testToString() {
		assertEquals(imgW1.toString(), "ImageWrap('foo.jpg', Wrap(Addition(x, x)), Wrap(y))");
		assertEquals(imgW2.toString(), "ImageWrap('vortex.jpg', Wrap(Ceil(x)), Wrap(y))");

	}
	
	// we test wrap functionality elsewhere
}
