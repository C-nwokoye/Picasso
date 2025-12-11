package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * abstract class that represents functions that take no functions in the picasso language
 * 
 * @author UJ Nwokoye
 */
public abstract class NoArgFunction extends ExpressionTreeNode {

	public NoArgFunction() {
		super();
	}

	@Override
	public abstract RGBColor evaluate(double x, double y);
	
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "()";
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof NoArgFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		return true;
		
		
	}

}
