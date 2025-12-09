package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * represents an operation that takes two arguments in the picasso language
 * 
 * @author UJ Nwokoye
 */
public abstract class BinaryOperator extends ExpressionTreeNode {
	
	ExpressionTreeNode leftTree;
	ExpressionTreeNode rightTree;
	
	public BinaryOperator(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		this.leftTree = param1;
		this.rightTree = param2;
	}
	
	abstract protected char getSign();
	
	@Override
	public String toString() {
		return "" + leftTree + this.getSign() + rightTree;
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
