//declare package
package view;

//imports
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;

import java.io.File;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.*;

//design panel class
public class DesignPanel extends JPanel {
	
	//selection tool and design grid dimensions
	public int SELECT_WIDTH = 19;
	public int SELECT_HEIGHT = 1;
	public int GRID_WIDTH = 50;
	public int GRID_HEIGHT = 20;
	
	//gui elements
	private JButton backButton = new JButton("Back");
	private JButton newButton = new JButton("New");
	private JPanel selectPanel = new JPanel();
	private JPanel gridPanel = new JPanel();
	private JButton[] selectButtonArray = new JButton[SELECT_WIDTH];
	private JLabel[][] gridLabelArray = new JLabel[GRID_WIDTH][GRID_HEIGHT];
	
	//blocks
	public Block[] blockArray = {
			new Block("dirt", true, 0, new ImageIcon("images/dirt.png"), new File("sound/dirt.wav")),
			new Block("grass", true, 0, new ImageIcon("images/grass.png"), new File("sound/grass.wav")),
			new Block("sand", true, 0, new ImageIcon("images/sand.png"), new File("sound/sand.wav")),
			new Block("stone", true, 0, new ImageIcon("images/stone.png"), new File("sound/stone.wav")),
			new Block("water", true, 0, new ImageIcon("images/water.png"), new File("sound/water.wav")),
			new Block("blossom", true, 0, new ImageIcon("images/blossom.png"), new File("sound/blossom.wav")),
			new Block("wood", true, 0, new ImageIcon("images/wood.png"), new File("sound/wood.wav")),
			new Block("dark wood", true, 0, new ImageIcon("images/dark wood.png"), new File("sound/wood.wav")),
			new Block("tile", true, 0, new ImageIcon("images/tile.png"), new File("sound/stone.wav")),
			new Block("diagonal", true, 0, new ImageIcon("images/diagonal.png"), new File("sound/stone.wav")),
			new Block("lava", true, 15, new ImageIcon("images/lava.png"), new File("sound/lava.wav")),
			new Block("spikes", true, 10, new ImageIcon("images/spikes.png"), new File("sound/spikes.wav")),
			new Block("poison", true, 5, new ImageIcon("images/poison.png"), new File("sound/poison.wav")),
			new Block("bunny", false, 0, new ImageIcon("images/bunny.png"), new File("sound/bunny.wav")),
			new Block("banana peel", true, 1, new ImageIcon("images/banana peel.png"), new File("sound/banana.wav")),
			new Block("puddle", true, 1, new ImageIcon("images/puddle.png"), new File("sound/puddle.wav")),
			new Block("fire", true, 5, new ImageIcon("images/fire.png"), new File("sound/fire.wav")),
			new Block("wall", false, 0, new ImageIcon("images/wall.png"), new File("sound/stone.wav")),
			new Block("eraser", false, 0, new ImageIcon("images/eraser.png"), new File("sound/eraser.wav"))};

	//constructor method
	public DesignPanel() {

		//set size, background colour and layout of panel
		setSize(1366, 768);
		setBackground(Color.decode("#ffd1dc"));
		setLayout(null);
		
		//set and add elements onto panel
		
		//buttons
		backButton.setBounds(50, 50, 100, 50);
		backButton.setFont(LevelDesignFrame.buttonFont);
		backButton.setBackground(Color.LIGHT_GRAY);
		add(backButton);
		
		newButton.setBounds(1200, 50, 100, 50);
		newButton.setFont(LevelDesignFrame.buttonFont);
		newButton.setBackground(Color.LIGHT_GRAY);
		add(newButton);
		
		//panels
		selectPanel.setBounds(200, 50, 50 * SELECT_WIDTH, 50 * SELECT_HEIGHT);
		selectPanel.setLayout(new GridLayout(SELECT_HEIGHT, SELECT_WIDTH));
		add(selectPanel);
		
		gridPanel.setBounds(50, 150, 25 * GRID_WIDTH, 25 * GRID_HEIGHT);
		gridPanel.setLayout(new GridLayout(GRID_HEIGHT, GRID_WIDTH));
		gridPanel.setBackground(Color.WHITE);
		add(gridPanel);
		
		//setup selection tool
		setupSelect();
		
		//setup design grid
		setupGrid();
	}
	
	//setup select method sets up the selection tool
	private void setupSelect() {
		
		//set and add each select button onto the select panel
		for (int index = 0; index < SELECT_WIDTH; index++) {
			selectButtonArray[index] = new JButton(blockArray[index].getImage());
			selectButtonArray[index].setBackground(Color.WHITE);
			selectPanel.add(selectButtonArray[index]);
		}
	}

	//setup grid method sets up the design grid
	private void setupGrid() {
		
		//set and add each grid label onto the grid panel
		for (int indexHeight = 0; indexHeight < GRID_HEIGHT; indexHeight++)
			for (int indexWidth = 0; indexWidth < GRID_WIDTH; indexWidth++) {
				gridLabelArray[indexWidth][indexHeight] = new JLabel();
				gridPanel.add(gridLabelArray[indexWidth][indexHeight]);
			}
	}
	
	//edit tile method edits the imageicon of the selected tile
	public void editTile(int x, int y, ImageIcon image) {
		
		//if the given image is the eraser, remove the imageicon from the selected tile
		if (image == blockArray[18].getImage())
			gridLabelArray[x][y].setIcon(null);
		
		//otherwise, set the given image as the selected tile's imageicon
		else
			gridLabelArray[x][y].setIcon(new ImageIcon(image.getImage().getScaledInstance(25, 25, java.awt.Image.SCALE_SMOOTH)));
	}
	
	//new grid method erases any blocks placed on the design grid
	public void newGrid() {
		
		//loop through the grid label array and remove the imageicons from each label
		for (int indexHeight = 0; indexHeight < GRID_HEIGHT; indexHeight++)
			for (int indexWidth = 0; indexWidth < GRID_WIDTH; indexWidth++)
				gridLabelArray[indexWidth][indexHeight].setIcon(null);
	}

	//back button listener method allows controller to access back button
	public void backButtonListener(ActionListener listener) {
		backButton.addActionListener(listener);
	}
	
	//new button listener method allows controller to access new button
	public void newButtonListener(ActionListener listener) {
		newButton.addActionListener(listener);
	}
	
	//select button array listener method allows controller to access select button array
	public void selectButtonArrayListener(ActionListener listener, int index) {
		selectButtonArray[index].addActionListener(listener);
	}
	
	//grid label array listener method allows controller to access grid label array
	public void gridLabelArrayListener(MouseListener listener, int x, int y) {
		gridLabelArray[x][y].addMouseListener(listener);
	}
}