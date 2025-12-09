package picasso.parser;

import java.io.FileNotFoundException;
import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.StringImage;
import picasso.parser.tokens.StringImageToken;
import picasso.parser.tokens.Token;

/**
 * Handles the parsing of the string image files
 * 
 * @author UJ Nwokoye
 */
public class StringImageAnalyzer implements SemanticAnalyzerInterface {

	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		
		StringImageToken filename = (StringImageToken) tokens.pop(); // pops the filename
		try {
			return new StringImage(filename.getFile());//get filename returns a string
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			return new StringImage(); // will set the image to be a black image
		}
	}
}
