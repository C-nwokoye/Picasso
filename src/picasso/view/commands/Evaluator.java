package picasso.view.commands;

import java.awt.Color;
import java.awt.Dimension;
import java.util.HashMap;
import java.util.Map;

import picasso.view.Frame;

import picasso.model.Pixmap;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.SemanticAnalyzerInterface;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.*;
import picasso.util.Command;

/**
 * Evaluate an expression for each pixel in a image.
 * 
 * @author Robert C Duvall
 * @author Sara Sprenkle
 */
public class Evaluator implements Command<Pixmap> {
	public static final double DOMAIN_MIN = -1;
	public static final double DOMAIN_MAX = 1;
	
	private Map<Integer, String> breedExp = new HashMap<Integer, String>();
	private int count = 0;
	
	private Frame userInput;
	private String input;

	/**
	 * Evaluate an expression for each point in the image.
	 */
	public void execute(Pixmap target) {
		// create the expression to evaluate just once
		ExpressionTreeNode expr = createExpression();
		// evaluate it for each pixel
		Dimension size = target.getSize();
		for (int imageY = 0; imageY < size.height; imageY++) {
			double evalY = imageToDomainScale(imageY, size.height);
			for (int imageX = 0; imageX < size.width; imageX++) {
				double evalX = imageToDomainScale(imageX, size.width);
				Color pixelColor = expr.evaluate(evalX, evalY).toJavaColor();
				target.setColor(imageX, imageY, pixelColor);
			}
		}
	}

	/**
	 * Convert from image space to domain space.
	 */
	protected double imageToDomainScale(int value, int bounds) {
		double range = DOMAIN_MAX - DOMAIN_MIN;
		return ((double) value / bounds) * range + DOMAIN_MIN;
	}
	
	/**
	 * Take user expression input
	 */
	// Evaluator for gui expressions
	public Evaluator(Frame userInput) {
		this.userInput = userInput;
	}
	// Evaluator for reading image files
	public Evaluator(String input) {
		this.input = input;
	}

	/**
	 * 
	 * A place holder for a more interesting way to build the expression.
	 */
	private ExpressionTreeNode createExpression() {
		// Note, when you're testing, you can use the ExpressionTreeGenerator to
		// generate expression trees from strings, or you can create expression
		// objects directly (as in the commented statement below).

		//String test = "floor(y)";
		// String test = "x + y";
//		String test = "cos(y)"; // can do this
//		String test = "clamp(y)"; // can do this
		String usedExpression;
		if (userInput != null) {
			usedExpression = userInput.getInputField().getText();
		} else {
			usedExpression = input;
		}
		
		count++;
		breedExp.put(count, usedExpression); // can then call this map when
		System.out.println(breedExp);
		
		ExpressionTreeGenerator expTreeGen = new ExpressionTreeGenerator();
		ExpressionTreeNode expNode = expTreeGen.makeExpression(usedExpression);
		
		if (expNode == null){
			throw new IllegalArgumentException("Invalid Expression: " + input);
		}
		return expNode;
		



		// return new Constant(0); // or this
		
		// return new Multiply( new X(), new Y() );
	}

}
