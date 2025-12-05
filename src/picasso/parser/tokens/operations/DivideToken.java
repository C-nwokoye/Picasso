package picasso.parser.tokens.operations;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;

/**
 * Represents the Division sign token
 * 
 * @author UJ Nwokoye
 */
public class DivideToken extends CharToken implements OperationInterface {

	public DivideToken() {
		super(CharConstants.SLASH);
	}
}
