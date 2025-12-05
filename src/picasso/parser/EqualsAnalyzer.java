package picasso.parser;

import java.util.Stack;

import picasso.parser.language.expressions.Variable;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Equals;
import picasso.parser.tokens.Token;

public class EqualsAnalyzer implements SemanticAnalyzerInterface {

    @Override
    public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
        tokens.pop(); // Remove the equals token
        
        ExpressionTreeNode rightSideOfTree = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
        ExpressionTreeNode leftETN = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

        // error catch
        if (!(leftETN instanceof Variable)) {
        	throw new ParseException("Left side must be a variable");
        }
        
        Variable leftSideOfTree = (Variable) leftETN;
        
        return new Equals(leftSideOfTree, rightSideOfTree);
    }
}