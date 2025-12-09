package picasso.parser.tokens;

/**
 * represents an image in picasso
 * 
 * @author UJ Nwokoye
 */
public class StringImageToken extends Token {

	private String filename;
	
	public StringImageToken(String value) {
		super("String Image token");
		filename = value;
	}

	public String getFile() {
		return filename;
	}
	
	public String toString() {
		return filename;
	}
	
	@Override
	public boolean isConstant() {
		return false;
	}

	@Override
	public boolean isFunction() {
		return false;
	}
}
