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
public class ImageClipAnalyzer extends TriArgFunctionAnalyzer {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		
		super.generateExpressionTree(tokens); // return a null value, used to instantiate imageClip parameters
		return new ImageClip(imgFile, xExp, yExp);
	}
}

