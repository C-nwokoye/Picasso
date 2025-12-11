package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * represents the equal sign token
 * 
 */
public class EqualToken extends CharToken implements OperationInterface {
	public EqualToken() {
		super(CharConstants.EQUAL);
	}
}
	