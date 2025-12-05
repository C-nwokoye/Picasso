package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Subtraction;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the minus (or Subtraction) operation
 * 
 * @author UJ Nwokoye
 */
public class MinusAnalyzer extends OperationAnalyzer implements SemanticAnalyzerInterface {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		super.generateExpressionTree(tokens); // return a null value, used to instantiate leftTree and rightTree
		
		return new Subtraction(leftTree, rightTree);
	}

}


