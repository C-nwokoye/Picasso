package picasso.view;

import javax.swing.JOptionPane;

import picasso.model.Pixmap;
import picasso.parser.ParseException;
import picasso.util.Command;


/**
 * Centralized location to handle error expressions to the GUI
 * 
 * @author Israel Mikkelson
 */

public class ErrorHandling {
	public static void handler(
		Command<Pixmap> command, Pixmap picture, Canvas canvas, Frame frame) {
		try {
			command.execute(picture);
			canvas.refresh();
		}
		
		// User Error Exceptions
		catch (ParseException e) {
			DisplayError(frame, canvas, picture, e);
			
		}
		
		catch (IllegalArgumentException e) {
			DisplayError(frame, canvas, picture, e);
		}
		
		//Programmer Error Exceptions
		catch (RuntimeException e) {
			e.printStackTrace();
			throw e;
		}
		
		//Other Error Catcher
		catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
			
		}
	}
		private static void DisplayError(Frame frame, Canvas canvas, Pixmap picture, Exception e) {
			picture.read("images/bigT.jpg");
			picture.setSize(canvas.getWidth(), canvas.getHeight());
			canvas.refresh();
			
			JOptionPane.showMessageDialog(frame, e.getMessage());
			e.printStackTrace();

		}
	}
		
