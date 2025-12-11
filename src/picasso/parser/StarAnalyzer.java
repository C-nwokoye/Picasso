package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Times;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the star or "times function".
 * 
 * @author Ethan Tai
 * 
 */
public class StarAnalyzer extends OperationAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		super.generateExpressionTree(tokens);
		
		return new Times(leftTree, rightTree);
	}

}
