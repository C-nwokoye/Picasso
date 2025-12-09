package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Negation;
import picasso.parser.tokens.Token;

/**
 * Handles the parsing of the negation operation that takes one expression as a parameter.
 * 
 * @author UJ Nwokoye
 * 
 */
public class NegateAnalyzer implements SemanticAnalyzerInterface {
		
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		// purpose of method is to instantiate leftTree and rightTree
		
		tokens.pop(); // Need to remove the top token
		
		return new Negation(SemanticAnalyzer.getInstance().generateExpressionTree(tokens));		
		
	}

}
