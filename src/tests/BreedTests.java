package tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import java.io.FileNotFoundException;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.ParseException;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Atan;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.AtanToken;
import picasso.view.commands.Evaluator;

public class BreedTests {

	private static ExpressionTreeGenerator parser;
	private Tokenizer tokenizer;
	private static Evaluator eval;

	/**
	 * Just need to get the semantic analyzer once. Calling getInstance again
	 * doesn't get a new/fresh instance.
	 * 
	 * @throws java.lang.Exception
	 */
	@BeforeAll
	static void setUpBeforeClass() throws Exception {
		parser = new ExpressionTreeGenerator();
		eval = new Evaluator("");
	}

	@BeforeEach
	public void setUp() throws Exception {
		tokenizer = new Tokenizer();
	}
	
	@Test
	public void testInput() {
		assertThrows(ParseException.class, () -> {
			eval.getBreed("x-", parser);
	    });
		
		assertThrows(ParseException.class, () -> {
			eval.getBreed("-", parser);
	    });
		
		assertThrows(ParseException.class, () -> {
			eval.getBreed("y++y", parser);
	    });
		
		eval.getBreed("x+y", parser);
		eval.getBreed("x^y", parser);
		
		assertTrue(eval.breedExp.containsValue("x+y"));
		assertTrue(eval.breedExp.containsValue("x^y"));
	
	}
	
}
