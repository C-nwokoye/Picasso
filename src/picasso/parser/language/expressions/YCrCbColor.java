package picasso.parser.language.expressions;

//import java.awt.Color;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Special color class for Picasso. Represents colors by their Y, Cb, and Cr
 * components. Each color component is on a scale of [-1,1]. When the color
 * is evaluated in the expression tree, it is the color.
 */
public class YCrCbColor extends ExpressionTreeNode {
	public static final double COLOR_MIN = -1;
	public static final double COLOR_MAX = 1;

	/** for testing */
	public static final double ERROR_TOLERANCE = 0.01;

	private double myY;
	private double myCr;
	private double myCb;

	/**
	 * Create an YCrCbColor object that has the given amount of red, green, and blue.
	 * All components are on a scale of [-1, 1]
	 * 
	 * @param luminance
	 * @param blue difference chroma
	 * @param red difference chroma
	 */
	public YCrCbColor(double y, double cr, double cb) {
		myY = y;
		myCr = cr;
		myCb = cb;
	}
	
	/**
	 * Create an YCbCrColor object, given a RGBColor object.
	 *All components are on a scale of [-1, 1]
	 * 
	 * @param an RGB object with range from [-1, 1]
	 * @return the value of the color component, scaled from [-1,1]
	 */
	public YCrCbColor(RGBColor color) {
		myY = ((0.299*RGBColor.toInt(color.getRed()) + 0.587*RGBColor.toInt(color.getGreen()) + 0.114*RGBColor.toInt(color.getBlue()))/255.0) * 2 - 1;
		myCr = ((0.5*RGBColor.toInt(color.getRed()) - 0.418688*RGBColor.toInt(color.getGreen()) - 0.081312*RGBColor.toInt(color.getBlue()) + 128) /255.0) * 2 - 1;
		myCb = ((-0.168736*RGBColor.toInt(color.getRed()) - 0.331264*RGBColor.toInt(color.getGreen()) + 0.5*RGBColor.toInt(color.getBlue()) + 128) /255.0) * 2 - 1;
	}

	/**
	 * Returns the amount of luminance, between COLOR_MIN and COLOR_MAX
	 * 
	 * @return the amount of luminance, between COLOR_MIN and COLOR_MAX
	 */
	public double getY() {
		return myY;
	}

	/**
	 * Returns the amount of red difference chroma, between COLOR_MIN and COLOR_MAX
	 * 
	 * @return the amount of red difference chroma, between COLOR_MIN and COLOR_MAX
	 */
	public double getCr() {
		return myCr;
	}

	/**
	 * Returns the amount of blue difference chroma, between COLOR_MIN and COLOR_MAX
	 * 
	 * @return the amount of blue difference chroma, between COLOR_MIN and COLOR_MAX)
	 */
	public double getCb() {
		return myCb;
	}
	
	/**
	 * Clamps the color components between COLOR_MIN and COLOR_MAX
	 */
	public void clamp() {
		myY = clamp(myY);
		myCr = clamp(myCr);
		myCb = clamp(myCb);
	}
	/**
	 * 
	 * @param o the other object
	 * @return true iff the other object is an YCrCbColor within ERROR_TOLERANCE for
	 *         each color component
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if (o instanceof YCrCbColor) {
			YCrCbColor other = (YCrCbColor) o;
			return ((Math.abs(myY - other.myY) < ERROR_TOLERANCE)
					&& (Math.abs(myCr - other.myCr) < ERROR_TOLERANCE)
					&& (Math.abs(myCb - other.myCb) < ERROR_TOLERANCE));
		}
		return false;
	}

	/**
	 * Returns the YCrCbColor as a String in the form "YCrCbColor: &lt;red&gt;
	 * &lt;green&gt; &lt;blue&gt;"
	 * 
	 * @return the YCrCbColor as a String in the form "YCrCb Color: &lt;red&gt;
	 *         &lt;green&gt; &lt;blue&gt;"
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		return "YCrCb Color: " + getY() + " " + getCr() + " " + getCb();
	}

	/**
	 * Clamps the value to between COLOR_MIN and COLOR_MAX
	 * 
	 * @param value to be clamped
	 * @return the value, clamped to between COLOR_MIN and COLOR_MAX
	 */
	protected static double clamp(double value) {
		return Math.max(COLOR_MIN, Math.min(COLOR_MAX, value));
	}
	
	/**
	 * Returns this color
	 * @param x
	 * @param y
	 * @return this color
	 * @see picasso.parser.language.ExpressionTreeNode#evaluate(double, double)
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		return new RGBColor(this);
	}

	

}

