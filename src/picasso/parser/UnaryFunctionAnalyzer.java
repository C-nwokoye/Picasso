package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.tokens.Token;

/**
 * Abstract class that parses a function that takes one expression as a parameter.
 * 
 * @author Sara Sprenkle, UJ Nwokoye
 * 
 */
public abstract class UnaryFunctionAnalyzer implements SemanticAnalyzerInterface {

	 
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); // Need to remove the top token
		// the parameter is the next token(s) on the stack.
		// But, it needs to be processed
		return SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
	}

}
