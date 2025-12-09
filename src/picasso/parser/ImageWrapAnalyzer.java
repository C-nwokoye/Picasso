package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.ImageWrap;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the imageWrap function
 * 
 * @author UJ Nwokoye
 */
public class ImageWrapAnalyzer extends TriArgFunctionAnalyzer {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		
		super.generateExpressionTree(tokens); // return a null value, used to instantiate imageClip parameters
		return new ImageWrap(imgFile, xExp, yExp);
	}
}
