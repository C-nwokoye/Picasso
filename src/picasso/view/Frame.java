package picasso.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.*;
import javax.swing.JFrame;
import javax.swing.JTextField;

import picasso.model.Pixmap;
import picasso.util.Command;
import picasso.util.ThreadedCommand;
import picasso.view.commands.*;

/**
 * Main container for the Picasso application
 *
 * @author Robert Duvall (rcd@cs.duke.edu)
 * 
 * @author Israel Mikkelson
 */
@SuppressWarnings("serial")
public class Frame extends JFrame implements ActionListener {
	public Frame(Dimension size) {
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		
		JTextField inputField = new JTextField(25);
		
		

		// create GUI components
		Canvas canvas = new Canvas(this);
		canvas.setSize(size);
		
		

		// add commands to test here
		ButtonPanel commands = new ButtonPanel(canvas);
		
		Pixmap picture = canvas.getPixmap();
		
		
		commands.add("Open", new Reader());
//		commands.add("Evaluate", new ThreadedCommand<Pixmap>(canvas, new Evaluator()));
		commands.add("Save", new Writer());
		
		commands.add("Evaluate Input", new Command<Pixmap>() {
			public void execute(Pixmap picture) {
				String input = inputField.getText();
				Evaluator expression = new Evaluator(input);
				expression.execute(picture);
				canvas.repaint();
					
			}
		});
		
		inputField.addActionListener(new ActionListener() {	
			public void actionPerformed(ActionEvent e) {
				String input = inputField.getText();
				Evaluator expression = new Evaluator(input);
				expression.execute(picture);
				canvas.repaint();
						
				}
		
			
		});
		
		javax.swing.JPanel topBar = new javax.swing.JPanel();
		// add our container to Frame and show it
		getContentPane().add(canvas, BorderLayout.CENTER);
		getContentPane().add(topBar, BorderLayout.NORTH);
		

		topBar.add(inputField);
		topBar.add(commands);
		
		pack();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		
	}
	
}