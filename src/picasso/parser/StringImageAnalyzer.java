package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.tokens.StringImageToken;
import picasso.parser.tokens.Token;

public class StringImageAnalyzer implements SemanticAnalyzerInterface {

	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		
		StringImageToken filename = (StringImageToken) tokens.pop(); // pops the filename
		
		return new StringImage(filename.getFile());
	}
}
