package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.BinaryOperator;
import picasso.parser.tokens.Token;

/**
 * Abstract class that that operation analyers inherit from
 * 
 * @author UJ Nwokoye
 */
public abstract class OperationAnalyzer implements SemanticAnalyzerInterface {

	ExpressionTreeNode rightTree;
	ExpressionTreeNode leftTree;
	
	BinaryOperator operation;
	
	/**
	 * the method is meant to only instantiate leftTree and rightTree for child classes to access.
	 * Method should be overriden by all child classes to change the return value.
	 * 
	 * @param tokens
	 * @return null
	 */
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		// purpose of method is to instantiate leftTree and rightTree
		
		tokens.pop(); // Need to remove the top token
		
		// removes both next two tokens from stack
		rightTree = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		leftTree = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		
		// is not called directly by semantic analyzer
		// called by child methods which will return the respective operation
		return operation;
	}
}
