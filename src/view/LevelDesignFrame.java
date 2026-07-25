//declare package
package view;

//imports
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

//level design frame class
public class LevelDesignFrame extends JFrame {
	
	//set starting panel as main menu panel
	private JPanel currentPanel = new MainMenuPanel();
	
	//level design tool logo
	private ImageIcon logo = new ImageIcon("images/logo.png");
	
	//custom fonts
	public static Font titleFont = new Font("Onyx", Font.PLAIN, 70);
	public static Font buttonFont = new Font("Onyx", Font.PLAIN, 30);
	public static Font textFont = new Font("Onyx", Font.PLAIN, 25);

	//constructor method
	public LevelDesignFrame() {
		
		//set size, title, logo and layout of frame
		setSize(1366, 768);
		setTitle("Level Design Tool");
		setIconImage(logo.getImage());
		setLayout(null);
		
		//make frame visible and exit on close
		setVisible(true);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
	}
	
	//set panel method allows controller to change this frame's panels
	public void setPanel(JPanel panel) {
		
		//remove the current panel
		remove(currentPanel);
		
		//make the given panel the current panel & add it to the frame
		currentPanel = panel;
		add(currentPanel);
		
		//update the frame so that the changes show up
		revalidate();
		repaint();
	}
}