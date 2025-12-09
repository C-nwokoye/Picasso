package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;
import picasso.util.Time;

/**
 * Represents t in a Picasso expression
 * 
 * @author Israel Mikkelson
 * 
 */
public class T extends ExpressionTreeNode {

	/**
	 * Returns the color represented by t. The value of x and y doesn't matter.
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		return new RGBColor(Time.t, Time.t, Time.t);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == this) {
			return true;
		}
		if (!(obj instanceof T)) {
			return false;
		}
		return true;
	}

	/**
	 * Returns "t", the representation of this variable in Picasso expressions
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "t";
	}

}
