package tests;

import static org.junit.Assert.assertThrows;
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
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;

public class StringImageTests {
	
	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private static StringImage img1;
	private static StringImage img2;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
		img1 = new StringImage("foo.jpg");
		img2 = new StringImage("vortex.jpg");
	}

	@BeforeEach
	public void setUp() throws Exception {
;
		tokenizer = new Tokenizer();

	}
	
	@Test
	public void testConversion() {
		assertEquals(StringImage.conversion(-1, 600), 0);
		assertEquals(StringImage.conversion(0, 600), 300);
		assertEquals(StringImage.conversion(1, 600), 600);
		
	}
	
	@Test
	public void testEquals() {
		StringImage dupe;
		try {
		dupe = new StringImage("foo.jpg");
		} catch (FileNotFoundException e) {
			dupe = new StringImage();
		}
		
		assertEquals(dupe, img1);
		assertEquals(img1, dupe);
		assertNotEquals(img1, img2);
		assertNotEquals(img2, img1);
		
		Floor val = new Floor(new X());
		
		assertNotEquals(img1, val);
		
	}
	
	@Test
	public void testInvalidFile() {
				
		assertThrows(FileNotFoundException.class, () -> {
	        new StringImage("img_does_not_exist.jpg");
	    });
		
		StringImage dne = new StringImage(); // calls default constructor
		
		assertEquals(new RGBColor(-1, -1, -1), dne.evaluate(1,1));
		assertEquals(new RGBColor(-1, -1, -1), dne.evaluate(0,0));
		assertEquals(new RGBColor(-1, -1, -1), dne.evaluate(-1,-1));
		assertEquals(new RGBColor(-1, -1, -1), dne.evaluate(1,-1));
		assertEquals(new RGBColor(-1, -1, -1), dne.evaluate(-1,1));	
		
	}
	
	@Test
	public void testToString() {
		assertEquals(img1.toString(), "foo.jpg");
		assertEquals(img2.toString(), "vortex.jpg");
	}
}
