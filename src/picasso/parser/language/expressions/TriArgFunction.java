package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Abstract class used to construct three-argument functions in Picasso
 * 
 * @author UJ Nwokoye
 */
public abstract class TriArgFunction extends ExpressionTreeNode {
	ExpressionTreeNode imageFile; 
	ExpressionTreeNode xExp;
	ExpressionTreeNode yExp;

	/**
	 * Used to construct three-argument functions in Picasso with the given parameters
	 * 
	 * @param imageFile the filename of the image
	 * @param xExp the x expression (2nd argument) of the thee-argument function
	 * @param yExp the y expression (3rd argument) of the three-argument function
	 */
	public TriArgFunction(ExpressionTreeNode param1, ExpressionTreeNode param2, ExpressionTreeNode param3) {
		this.imageFile = param1;
		this.xExp = param2;
		this.yExp = param3;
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
		StringImage file = (StringImage)imageFile;
		String filename = file.toString();
		return classname.substring(classname.lastIndexOf(".") + 1) + "('" + filename + "', "+ xExp + ", " + yExp + ")";
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof TriArgFunction)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		TriArgFunction maf = (TriArgFunction) o;

		// check if their parameters are equal
		if ((!this.imageFile.equals(maf.imageFile)) || (!this.xExp.equals(maf.xExp)) || (!this.yExp.equals(maf.yExp))) {
			return false;
		}
		return true;
		
		
	}
	

}
