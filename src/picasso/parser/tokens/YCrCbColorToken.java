/**
 * 
 */
package picasso.parser.tokens;

/**
 * Represents a YCrCb color (using double values).
 * A YCrCbColorToken is immutable: once created it doesn't change.
 * 
 * @author Ethan Tai
 *
 */
public class YCrCbColorToken extends Token {

	private final double y;
	private final double cr;
	private final double cb;

	/**
	 * Constructs a token representing the value
	 * 
	 * @param y amount of luminance within range [-1,1]
	 * @param cr amount of red difference chroma within range [-1,1]
	 * @param cb amount of blue difference chroma within range [-1,1]
	 */
	public YCrCbColorToken(double y, double cr, double cb) {
		super("YCrCb Color Token");
		boolean error = false;
		String errorMsg = "";
		if (y < -1 || y > 1) {
			error = true;
			errorMsg += " must be within range [-1,1]. ";
		}
		if (cr < -1 || cr > 1) {
			error = true;
			errorMsg += "Green must be within range [-1,1]. ";
		}
		if (cb < -1 || cb > 1) {
			error = true;
			errorMsg += "Blue must be within range [-1,1].";
		}

		if (error) {
			throw new IllegalArgumentException(errorMsg);
		}

		this.y = y;
		this.cr = cr;
		this.cb = cb;
	}

	public static boolean isValidValue(double value) {
		return (value >= -1 && value <= 1);
	}

	/**
	 * @return true iff o is a NumberToken with same value
	 */
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if (!(o instanceof ColorToken)) {
			return false;
		}
		YCrCbColorToken other = (YCrCbColorToken) o;
		return y == other.y && cr == other.cr && cb == other.cb;
	}

	public String toString() {
		return super.toString() + ": " + y + "," + cr + "," + cb;
	}

	/**
	 * @return the luminance
	 */
	public double getY() {
		return y;
	}

	/**
	 * @return the red difference chroma
	 */
	public double getCr() {
		return cr;
	}

	/**
	 * @return the blue difference chroma
	 */
	public double getCb() {
		return cb;
	}

	@Override
	public boolean isConstant() {
		return true;
	}

	@Override
	public boolean isFunction() {
		return false;
	}

}

