package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents an equal token.
 * 
 * @author Javan Hirwa
 * 
 */

public class EqualToken extends CharToken implements OperationInterface {
	public EqualToken() {
		super(CharConstants.EQUAL);
	}
}
	