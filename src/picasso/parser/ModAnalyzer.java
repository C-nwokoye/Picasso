package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Modulo;
import picasso.parser.tokens.Token;

/**
 * handles parsing the mod operation
 * 
 * @author UJ Nwokoye
 */
public class ModAnalyzer extends OperationAnalyzer {
	
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		super.generateExpressionTree(tokens); // return a null value, used to instantiate leftTree and rightTree
		
		return new Modulo(leftTree, rightTree);
	}

}
