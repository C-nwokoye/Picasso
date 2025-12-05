package picasso.parser.language.expressions;

import picasso.parser.language.CharConstants;
import picasso.parser.tokens.chars.CharToken;
import picasso.parser.tokens.operations.OperationInterface;

public class EqualToken extends CharToken implements OperationInterface {
	public EqualToken() {
		super(CharConstants.EQUAL);
	}
}
	