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
import picasso.parser.language.expressions.Times;
import picasso.parser.language.expressions.Floor;
import picasso.parser.language.expressions.Addition;
import picasso.parser.language.expressions.Ceil;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.X;
import picasso.parser.language.expressions.Y;
import picasso.parser.tokens.IdentifierToken;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.chars.LeftParenToken;
import picasso.parser.tokens.chars.RightParenToken;
import picasso.parser.tokens.functions.FloorToken;
import picasso.parser.tokens.functions.CeilToken;
import picasso.parser.tokens.operations.StarToken;
import picasso.parser.tokens.operations.PlusToken;




public class TimesTests {
	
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
	public void testTimesEvaluation() {
		Times myTree = new Times(new X(), new Y());

		// some straightforward tests
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0));
		assertEquals(new RGBColor(-1, -1, -1), myTree.evaluate(1, -1));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0, 0.5));
		assertEquals(new RGBColor(0, 0, 0), myTree.evaluate(0.5, 0));
		assertEquals(new RGBColor(1, 1, 1), myTree.evaluate(-1, -1));
		assertEquals(new RGBColor(0.25, 0.25, 0.25), myTree.evaluate(0.5, 0.5));
		assertEquals(new RGBColor(-0.1, -0.1, -0.1), myTree.evaluate(-0.2, 0.5));
		
		assertEquals(new RGBColor(0.25, 0.25, 0.25), myTree.evaluate(0.5, 0.5));
		assertEquals(new RGBColor(-0.1, -0.1, -0.1), myTree.evaluate(-0.2, 0.5));

		// test the ints; remember that y's value doesn't matter

		double[] tests = { -0.5, -.005, .005, 0.5 };

		for (double testVal : tests) {
			double timesTestVal = testVal * testVal;
			assertEquals(new RGBColor(timesTestVal, timesTestVal, timesTestVal), myTree.evaluate(testVal, testVal));
		}
	}

	@Test
	public void testEquals() {
		ExpressionTreeNode times = new Times(new X(), new Y());
		ExpressionTreeNode timesSame = new Times(new X(), new Y());
		ExpressionTreeNode timesDifferent = new Times(new Y(), new Y());

		assertEquals(times, times);
		assertEquals(timesSame, times);

		assertNotEquals(times, timesDifferent);
		assertNotEquals(timesDifferent, timesSame);

	}
	
	@Test
	public void testOrder() {
		String expression = "y+x*y";
		String expressionAst = "y+y*x";
		ExpressionTreeNode expressionNode = parser.makeExpression(expression);
		ExpressionTreeNode expressionNode1 = parser.makeExpression(expressionAst);
		
		assertEquals(expressionNode.evaluate(0.5, 0.5), new RGBColor(0.75,0.75,0.75));
		assertEquals(expressionNode.evaluate(0.25, 0.5), new RGBColor(0.625,0.625,0.625));
		
		assertEquals(expressionNode1.evaluate(0.5, 0.5), new RGBColor(0.75,0.75,0.75));
		assertEquals(expressionNode1.evaluate(0.25, 0.5), new RGBColor(0.625,0.625,0.625));
		
		String expressionComp = "x*x+y*y";
		
		ExpressionTreeNode expressionNode2 = parser.makeExpression(expressionComp);
		
		assertEquals(expressionNode2.evaluate(0.2, 0.2), new RGBColor(0.08,0.08,0.08));
		assertEquals(expressionNode2.evaluate(0.1, 0.5), new RGBColor(0.26,0.26,0.26));
		
	}
	
	// some more tests
	@Test
	public void testTokenizeBasicFunctionExpression() {
		String expression = "x*y";
		List<Token> tokens = tokenizer.parseTokens(expression);
		assertEquals(new IdentifierToken("x"), tokens.get(0));
		assertEquals(new StarToken(), tokens.get(1));
		assertEquals(new IdentifierToken("y"), tokens.get(2));
		
		String expression2 = "y+x*y";
		List<Token> tokens2 = tokenizer.parseTokens(expression2);
		assertEquals(new IdentifierToken("y"), tokens2.get(0));
		assertEquals(new PlusToken(), tokens2.get(1));
		assertEquals(new IdentifierToken("x"), tokens2.get(2));
		assertEquals(new StarToken(), tokens2.get(3));
		assertEquals(new IdentifierToken("y"), tokens2.get(4));	
		
	}
	

}

