package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents a function that takes two arguments in the picasso langugae
 * 
 * @author UJ Nwokoye
 *
 */
public abstract class BinaryFunction extends ExpressionTreeNode {

	ExpressionTreeNode param1;
	ExpressionTreeNode param2;

	/**
	 * constructs a unary function that takes only one parameter
	 * 
	 * @param param1 the first parameter of the binary function
	 * @param param2 the second parameter of the binary function
	 */
	public BinaryFunction(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		this.param1 = param1;
		this.param2 = param2;
	}

	/**
	 * Returns the string representation of the function in the format "<ClassName>:
	 * <parameter>"
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + param1 + ", " + param2 + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof BinaryFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		BinaryFunction bf = (BinaryFunction) o;

		// check if their parameters are equal
		if ((!this.param1.equals(bf.param1)) || !(this.param2.equals(bf.param2))) {
			return false;
		}
		return true;
	}
	

}
