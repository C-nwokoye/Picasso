package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.BinaryOperator;
import picasso.parser.tokens.Token;

public abstract class OperationAnalyzer implements SemanticAnalyzerInterface {

	ExpressionTreeNode rightTree;
	ExpressionTreeNode leftTree;
	
	BinaryOperator operation;
	
	/**
	 * 
	 * @param tokens
	 * @return
	 * @see picasso.parser.SemanticAnalyzerInterface#generateExpressionTree(java.util.Stack)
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
