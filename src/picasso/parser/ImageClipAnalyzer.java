package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.ImageClip;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the imageClip function
 * 
 * @author UJ Nwokoye
 */
public class ImageClipAnalyzer implements SemanticAnalyzerInterface {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		tokens.pop(); 
		// the parameter is the next token(s) on the stack.
		// But, it needs to be processed
		ExpressionTreeNode yExp = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		// paramETN1 will be the y expression
		ExpressionTreeNode xExp = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		// paramETN2 will be the x expression
		ExpressionTreeNode imgFile = SemanticAnalyzer.getInstance().generateExpressionTree(tokens);
		// paramETN3 will be the filename
		
		return new ImageClip(imgFile, xExp, yExp);
	}
}

