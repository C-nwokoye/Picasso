package tests;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.Test;

import picasso.parser.*;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.tokens.*;
import picasso.parser.tokens.operations.EqualToken;

import java.util.List;


public class EqualTests {
	
	private Tokenizer tokenizer = new Tokenizer();
	private static ExpressionTreeGenerator parser;
	
	@BeforeEach
    public void setUp() {
		IdentifierAnalyzer.reset();
		
    }
	
	@Test
    public void testTokenizeSimpleAssignment() {
        String expression = "a = 0.5";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(3, tokens.size());
        assertEquals(new IdentifierToken("a"), tokens.get(0));
        assertEquals(new EqualToken(), tokens.get(1));
        assertEquals(new NumberToken(0.5), tokens.get(2));
    }

	@Test
	public void testStoresVariable() {
        // Creates a variable and checks if it's saved
        Variable name = new Variable("gray");
        RGBColor expression = new RGBColor(0,0,0);
        new Equal(name, expression);
        
        ExpressionTreeNode saved = IdentifierAnalyzer.getVariable("gray");
        assertEquals(expression, saved);
	}
       
    @Test
    public void testMultipleAssignments() {
        // Gives the variable a new expression
        Variable name1 = new Variable("a");
        RGBColor expression1 = new RGBColor(0.5,0.5,0.5);
        new Equal(name1, expression1);
        
        Variable name2 = new Variable("a");
        RGBColor expression2 = new RGBColor(-0.5,-0.5,-0.5);
        new Equal(name2, expression2);
        
        ExpressionTreeNode saved = IdentifierAnalyzer.getVariable("a");
        
        assertEquals(expression2, saved);
    }
    
    @Test
    public void testMultipleVariables() {
        // Gives the expression a variable
        Variable b = new Variable("b");
        new Equal(b, new RGBColor(0.4,0.4,0.4));

        Variable a = new Variable("a");
        ExpressionTreeNode expression = new Addition(new Variable("b"), new RGBColor(0.2,0.2,0.2));
        new Equal(a, expression);
        
        ExpressionTreeNode saved = IdentifierAnalyzer.getVariable("a");

        assertEquals(expression, saved);
    }
    
    @Test
    public void testVariableGetName() {
        Variable name = new Variable("test");
        assertEquals("test", name.getName());
    }
    
    @Test(expected = ParseException.class)
    public void testUndefinedVariable() {
        Variable undefined = new Variable("undefined");
        undefined.evaluate(0.0, 0.0);
    }
    
    @Test
	public void testEqualFunction() {
    	// string to expression
    	parser = new ExpressionTreeGenerator();
    	
    	ExpressionTreeNode e = parser.makeExpression("a = -1");

    	assertTrue(e instanceof Equal);
        
        Equal equalExpr = (Equal) e;
        
        RGBColor result = equalExpr.evaluate(0.0, 0.0);
        assertEquals(-1, result.getRed(), 0.001);

        Variable a = new Variable("a");
        RGBColor aValue = a.evaluate(0.0, 0.0);
        assertEquals(-1, aValue.getRed(), 0.001);
	}
    
}
