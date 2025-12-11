package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.YCrCbToRGB;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the YCrCbToRGB or "YCrCbToRGB function".
 * 
 * @author Ethan Tai
 * 
 */
public class YCrCbToRGBAnalyzer extends UnaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		
		return new YCrCbToRGB(super.generateExpressionTree(tokens));
	}

}