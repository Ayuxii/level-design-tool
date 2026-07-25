//declare package
package view;

//imports
import java.awt.Color;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

//help panel class
public class HelpPanel extends JPanel {
	
	//gui elements
	private JButton backButton = new JButton("Back");
	private JLabel instructionsTitleLabel = new JLabel("Instructions");
	private JLabel instructionsLabel = new JLabel(
			"<html>Select an asset from the toolbar at the top of the design editor screen and either click or click and drag on the white "
			+ "space to place your selected block. Use the eraser on the far right of that same toolbar to remove tiles from your design. "
			+ "The \"New\" button clears your canvas, allowing you to start a new design (take a screenshot before clicking this button to "
			+ "save your current design as it will be permanently erased with no way to retrieve it once the button has been pressed).</html>");

	//constructor method
	public HelpPanel() {

		//set size, background colour and layout of panel
		setSize(1366, 768);
		setBackground(Color.decode("#ffd1dc"));
		setLayout(null);
		
		//set and add elements onto panel
		
		//back button
		backButton.setBounds(50, 50, 100, 50);
		backButton.setFont(LevelDesignFrame.buttonFont);
		backButton.setBackground(Color.LIGHT_GRAY);
		add(backButton);
		
		//labels
		instructionsTitleLabel.setBounds(570, 50, 300, 100);
		instructionsTitleLabel.setFont(LevelDesignFrame.titleFont);
		add(instructionsTitleLabel);
		
		instructionsLabel.setBounds(100, 100, 1100, 300);
		instructionsLabel.setFont(LevelDesignFrame.textFont);
		add(instructionsLabel);
	}
	
	//back button listener method allows controller to access back button
	public void backButtonListener(ActionListener listener) {
		backButton.addActionListener(listener);
	}
}