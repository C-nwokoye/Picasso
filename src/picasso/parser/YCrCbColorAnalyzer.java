/**
 * 
 */
package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.RGBColor;
import picasso.parser.language.expressions.YCrCbColor;
import picasso.parser.tokens.YCrCbColorToken;
import picasso.parser.tokens.Token;

/**
 * SemanticAnalyzer for an YCrCb Color
 * 
 * @author Ethan Tai
 * 
 */
public class YCrCbColorAnalyzer implements SemanticAnalyzerInterface {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		Token t = tokens.pop();
		if( ! ( t instanceof YCrCbColorToken )) {
			// XXX: Look into this more.  Is this even possible?
			throw new ParseException("Expected a color");
		}
		YCrCbColorToken ct = (YCrCbColorToken) t;
		return new YCrCbColor(ct.getY(), ct.getCr(), ct.getCb());
	}
}
