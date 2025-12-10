package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.BinaryFunction;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes two expressions as parameters.
 * 
 * @author Sara Sprenkle, UJ Nwokoye
 * 
 */
public abstract class BinaryFunctionAnalyzer implements SemanticAnalyzerInterface {

	ExpressionTreeNode xExp;
	ExpressionTreeNode yExp;
	
	BinaryFunction func;
	
	/**
	 * the method is meant to only instantiate xExp and yExp for child classes to access.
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
		yExp = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		xExp = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);

		
		// is not called directly by semantic analyzer
		// called by child methods which will return the respective operation
		return func;
	}
	
}
