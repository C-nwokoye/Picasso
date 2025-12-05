package tests;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;
import picasso.parser.*;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.parser.tokens.*;
import picasso.parser.tokens.operations.EqualToken;

import java.util.List;


public class EqualTests {
	
	private Tokenizer tokenizer;
	
	@Before
    public void setUp() {
        IdentifierAnalyzer.idToExpression.clear();
        tokenizer = new Tokenizer();
    }
	
	@Test
    public void testTokenizeSimpleAssignment() {
        String expression = "x = 0.5";
        List<Token> tokens = tokenizer.parseTokens(expression);
        
        assertEquals(3, tokens.size());
        assertEquals(new IdentifierToken("x"), tokens.get(0));
        assertEquals(new EqualToken(), tokens.get(1));
        assertEquals(new NumberToken(0.5), tokens.get(2));
    }

	@Test
	public void testStoresVariable() {
        // Creates a variable and checks if it's saved
        Variable name = new Variable("gray");
        RGBColor expression = new RGBColor(0,0,0);
        new Equal(name, expression);
        
        ExpressionTreeNode saved = IdentifierAnalyzer.idToExpression.get("gray");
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
        
        ExpressionTreeNode saved = IdentifierAnalyzer.idToExpression.get("a");
        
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
        
        ExpressionTreeNode saved = IdentifierAnalyzer.idToExpression.get("a");

        assertEquals(expression, saved);
    }
    
    @Test
    public void testVariableGetName() {
        Variable name = new Variable("test");
        assertEquals("test", name.getName());
    }
}
