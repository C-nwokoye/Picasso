package tests;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.ParseException;
import picasso.parser.SemanticAnalyzer;
import picasso.parser.Tokenizer;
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
