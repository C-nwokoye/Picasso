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
	
	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (!obj.getClass().equals(this.getClass())) {
			return false;
		}
		
		StringImageToken t = (StringImageToken) obj;
		
		return this.filename.equals(t.filename);
	}
}
