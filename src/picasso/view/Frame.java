package picasso.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.OverlayLayout;
import javax.swing.Timer;


import picasso.model.Pixmap;
import picasso.parser.ParseException;
import picasso.util.Command;
import picasso.util.ThreadedCommand;
import picasso.util.Time;
// import picasso.util.ThreadedCommand;
import picasso.view.commands.*;

/**
 * Main container for the Picasso application
 *
 * @author Robert Duvall (rcd@cs.duke.edu)
 * 
 * @author Israel Mikkelson
 * @author Edison Dokken
 */
@SuppressWarnings("serial")
public class Frame extends JFrame {
	
	private JTextField inputField;
	private Canvas canvas;
	private JButton evalButton;
	private Evaluator evaluator = new Evaluator(Frame.this);
	
	private Timer timer;
	private double step = 0.02;
	
	private List<String> expressionHistory = new ArrayList<String>();
	private int historyIndex = -1;
	
	// Catches thrown exceptions to display to the user, more to be implemented as progression continues
	Command<Pixmap> testEval = new Command<Pixmap>(){
		@Override
		public void execute(Pixmap picture) {
		
			try {
				evaluator.execute(picture);
			}
			
			catch (IllegalArgumentException e) {
				picture.read("images/bigT.jpg");
				picture.setSize(canvas.getWidth(), canvas.getHeight());
				canvas.repaint();
				JOptionPane.showMessageDialog(Frame.this, "You have a syntax error in your equation.\n" +
				"Don't worry friend, tERRORy Crews is here to help.");
			}
			
			catch (ParseException e) {
				e.printStackTrace();
				picture.read("images/bigT.jpg");
				picture.setSize(canvas.getWidth(), canvas.getHeight());
				canvas.repaint();
				JOptionPane.showMessageDialog(Frame.this, "'Whoopsy! Looks like a Parse Exception my friend!'\n" +
				"Double check that your expression is complete ʕ •ᴥ•ʔ\n" +
				"No need to thank me, tERRORy Crews is here to help!"

				);
			}
			
			
			catch (RuntimeException e) {
				e.printStackTrace();
				throw e;
			}
		}
	};
	
	Command<Pixmap> testOpen = new Command<Pixmap>(){
		@Override
		public void execute(Pixmap picture) {
		
			try {
				new Reader(evaluator).execute(picture);
			}
			catch (Exception e) {
				picture.read("images/bigT.jpg");
				picture.setSize(canvas.getWidth(), canvas.getHeight());
				canvas.repaint();
				JOptionPane.showMessageDialog(Frame.this, "Oops! Looks like you selected the wrong file type!\n" +
				"Try Again!\n" +
				"tERRORy Crews at your service!");
			}
		
			
		}
		
	};
	// Creates Gui for displaying images, canvas is a fixed square with buttons on top
	public Frame(Dimension size) {
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		
		//timer t
		timer = new Timer(300, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				
				Time.t = Time.t + step;
				if (Time.t >= 1) {
					Time.t = 1;
					step = -step;
				}
				else if (Time.t <= -1) {
					Time.t = -1;
					step = -step;
				}
				
				//Time.t = Time.t + step;
				evalButton.doClick();
			}
		});
	
		// create GUI components
		inputField = new JTextField(35);
		canvas = new Canvas(this);
		canvas.setPreferredSize(new Dimension(700,700));
		JPanel box = new JPanel();
		box.setLayout(new OverlayLayout(box));
		box.add(canvas);
		

		// add commands to test here
		ButtonPanel commands = new ButtonPanel(canvas);
		
		commands.add("Open", new ThreadedCommand<Pixmap>(canvas, testOpen));
		commands.add("Save", new Writer());
		evalButton = commands.add("Evaluate", new ThreadedCommand<Pixmap>(canvas, testEval));
		commands.add("Start", new Command<Pixmap>() {
			@Override
			public void execute(Pixmap picture) {
				timer.start();
			}
		});
		commands.add("Stop", new Command<Pixmap>() {
			@Override
			public void execute(Pixmap picture) {
				timer.stop();
			}
		});
		

     	inputField.addActionListener(new ActionListener() {	
     		@Override
			public void actionPerformed(ActionEvent e) { 
     			evalButton.doClick();
		
				}
			});
     	
     	//Manages history of expressions in the text bar
     	inputField.addKeyListener(new KeyListener() {
     		@Override
     		public void keyPressed(KeyEvent e) {
     			int keyCode = e.getKeyCode();
     			
     			if ((keyCode == KeyEvent.VK_UP) && (historyIndex > 0)) {
     				historyIndex -= 1;
     				inputField.setText(expressionHistory.get(historyIndex));
     			}
     			
     			if ((keyCode == KeyEvent.VK_DOWN) && (historyIndex < expressionHistory.size() - 1)) {
     				historyIndex += 1;
     				inputField.setText(expressionHistory.get(historyIndex));
     			}
     		}
     		
     		@Override
     		public void keyReleased(KeyEvent e) {
     			
     		}
     		
     		@Override
     		public void keyTyped(KeyEvent e) {
     			
     		}
     	});
		
		javax.swing.JPanel topBar = new javax.swing.JPanel();
		// add our container to Frame and show it
		getContentPane().add(box, BorderLayout.CENTER);
		getContentPane().add(topBar, BorderLayout.NORTH);
		
	

		topBar.add(inputField);
		topBar.add(commands);
		pack();
		
	}
	
	// Getter method
	public JTextField getInputField() {
		//Looks for specific history lookup
		if (inputField.getText().startsWith("$")) {
			String historyLookup = inputField.getText().substring(1);
			historyIndex = Integer.parseInt(historyLookup);
			inputField.setText(expressionHistory.get(historyIndex));
		}
		else {
		
			expressionHistory.add(inputField.getText());
		
			if (expressionHistory.size() -1 != historyIndex)
				historyIndex = expressionHistory.size() - 1;
			else
				historyIndex += 1;
		}

		return inputField;
		
	}
}