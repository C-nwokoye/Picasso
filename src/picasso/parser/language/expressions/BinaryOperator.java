package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

public abstract class BinaryOperator extends ExpressionTreeNode {
	
	ExpressionTreeNode leftTree;
	ExpressionTreeNode rightTree;
	
	public BinaryOperator(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		this.leftTree = param1;
		this.rightTree = param2;
	}
	
	@Override
	public String toString() {
		String classname = this.getClass().getName();
		return classname.substring(classname.lastIndexOf(".") + 1) + "(" + leftTree + ", " + rightTree + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (!(o instanceof BinaryOperator)) {
			return false;
		}

		// Make sure the objects are the same type

		if (o.getClass() != this.getClass()) {
			return false;
		}

		BinaryOperator bf = (BinaryOperator) o;

		// check if their parameters are equal
		if ((!this.rightTree.equals(bf.rightTree)) || (!this.leftTree.equals(bf.leftTree))) {
			return false;
		}
		return true;
	}
	
	

}
