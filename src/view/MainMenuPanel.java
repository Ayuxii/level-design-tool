//declare package
package view;

//imports
import java.awt.Color;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

//main menu panel class
public class MainMenuPanel extends JPanel {

	//gui elements
	private JLabel titleLabel = new JLabel("Level Design Tool");
	private JButton startButton = new JButton("Start");
	private JButton helpButton = new JButton("Help");
	private JLabel upperLeftHighlight = new JLabel(new ImageIcon("images/upper left highlight.png"));
	private JLabel upperRightFlower = new JLabel(new ImageIcon("images/upper right flower.png"));
	private JLabel bottomLeftFlower = new JLabel(new ImageIcon("images/bottom left flower.png"));
	private JLabel bottomRightHighlight = new JLabel(new ImageIcon("images/bottom right highlight.png"));
	
	//constructor method
	public MainMenuPanel() {
		
		//set size, background colour and layout of panel
		setSize(1366, 768);
		setBackground(Color.decode("#ffd1dc"));
		setLayout(null);
		
		//set and add elements onto panel
		
		//title label
		titleLabel.setBounds(530, 300, 300, 100);
		titleLabel.setFont(LevelDesignFrame.titleFont);
		add(titleLabel);
		
		//buttons
		startButton.setBounds(620, 500, 100, 50);
		startButton.setFont(LevelDesignFrame.buttonFont);
		startButton.setBackground(Color.LIGHT_GRAY);
		add(startButton);
		
		helpButton.setBounds(900, 150, 100, 50);
		helpButton.setFont(LevelDesignFrame.buttonFont);
		helpButton.setBackground(Color.LIGHT_GRAY);
		add(helpButton);
		
		//decorations
		upperLeftHighlight.setBounds(450, 230, 100, 100);
		add(upperLeftHighlight);
		
		upperRightFlower.setBounds(1100, 50, 198, 198);
		add(upperRightFlower);
		
		bottomLeftFlower.setBounds(50, 350, 290, 290);
		add(bottomLeftFlower);
		
		bottomRightHighlight.setBounds(810, 360, 103, 103);
		add(bottomRightHighlight);
	}
	
	//start button listener method allows controller to access start button
	public void startButtonListener(ActionListener listener) {
		startButton.addActionListener(listener);
	}
	
	//help button listener method allows controller to access help button
	public void helpButtonListener(ActionListener listener) {
		helpButton.addActionListener(listener);
	}
}