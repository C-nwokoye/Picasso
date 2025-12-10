package picasso.view.commands;

import java.awt.Color;
import java.awt.Dimension;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import picasso.view.Frame;

import picasso.model.Pixmap;
import picasso.parser.ExpressionTreeGenerator;
import picasso.parser.ParseException;
import picasso.parser.SemanticAnalyzerInterface;
import picasso.parser.language.CharConstants;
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
	
	private final char[] chars = {CharConstants.SLASH, CharConstants.PLUS, 
			CharConstants.MINUS, CharConstants.MOD, CharConstants.CARET, CharConstants.STAR};
	Random random = new Random();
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
	 * Updates expression to be used by evaluator
	 */
	public void setInput(String newInput) {
		this.input = newInput;
	}

	/**
	 * 
	 * A place holder for a more interesting way to build the expression.
	 */
	private ExpressionTreeNode createExpression() {
		// Note, when you're testing, you can use the ExpressionTreeGenerator to
		// generate expression trees from strings, or you can create expression
		// objects directly (as in the commented statement below).

		String usedExpression;
		String textInput = userInput.getInputField().getText();
		
		if (textInput != null && !textInput.isEmpty()) { //check for any text input from user
			usedExpression = textInput;
			input = "";
			
		} else if (input != null && !input.isEmpty()){ //check for file openings
			usedExpression = input; 
		} else {
			usedExpression = "";
		}
		
		ExpressionTreeGenerator expTreeGen = new ExpressionTreeGenerator();
		ExpressionTreeNode expNode;
		
		String breed = getBreed(usedExpression, expTreeGen); // the expression resulting from breed
		
		if (usedExpression.equals("")){
			if (breedExp.isEmpty()) {
				throw new IllegalArgumentException("no past expressions to breed");
			} else {
			expNode = expTreeGen.makeExpression(breed);
			}
		} else {
			breedExp.put(breedExp.size(), breed); // adding bred expression to the breedExp map
			expNode = expTreeGen.makeExpression(usedExpression);
		}
		
		if (expNode == null){

			breedExp.remove(breedExp.size());
			throw new IllegalArgumentException("Invalid Expression: " + usedExpression);

		}
		
		return expNode;
		

	}
	
	/**
	 * used to generate a bred expression based off of up to 5 previous expressions (not unique)
	 * 
	 * @param usedExpression the expression being added to the dictionary of past expressions
	 * @return a string expression of past expressions combined
	 */
	private String getBreed(String usedExpression, ExpressionTreeGenerator parser) {
		if (!(usedExpression.equals("") || breedExp.containsValue(usedExpression))) {
			try {
				parser.makeExpression(usedExpression);
				breedExp.put(breedExp.size(), usedExpression); // first key should be 0
			} catch (ParseException e) {
				// if expression is invalid, it is dealt with elsewhere
			}
		}		
		if (usedExpression.equals("") && breedExp.isEmpty()) {
			return "";
		}
		
		int leftExp = random.nextInt(breedExp.size());
		int rightExp;
		int op; 
		StringBuilder sb = new StringBuilder(breedExp.get(leftExp));
		
		for(int i=0; i<random.nextInt(5); i++) { // will combine up to 5 expressions
			rightExp = random.nextInt(breedExp.size());
			op = random.nextInt(chars.length);
			sb.append(chars[op]);
			sb.append(breedExp.get(rightExp));
		}
		
		return sb.toString();
	}
	
	 

}
