package picasso.parser;

import java.util.Stack;

import picasso.parser.language.expressions.Variable;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Equal;
import picasso.parser.tokens.Token;
import picasso.parser.tokens.IdentifierToken;

/**
 * Handles parsing the equal function.
 * 
 * @author Javan Hirwa
 * 
 */

public class EqualAnalyzer implements SemanticAnalyzerInterface {

    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
    	tokens.pop();
        
        ExpressionTreeNode rightSideOfTree = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
        
        if (tokens.isEmpty()) {
            throw new ParseException("Missing variable name");
        }
        
        Token leftToken = tokens.pop();
        
        if (!(leftToken instanceof IdentifierToken)) {
        	throw new ParseException("Left side must be a variable name " + leftToken);
        }
        
        IdentifierToken variableName = (IdentifierToken) leftToken;
        Variable leftSideOfTree = new Variable(variableName.getName());
        
        return new Equal(leftSideOfTree, rightSideOfTree);
    }
}