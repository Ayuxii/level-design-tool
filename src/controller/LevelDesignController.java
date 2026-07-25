//declare package
package controller;

//imports
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.io.File;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import model.*;
import view.*;

//level design controller class
public class LevelDesignController {
	
	//frame and panels
	private LevelDesignFrame frame = new LevelDesignFrame();
	private MainMenuPanel mainMenuPanel = new MainMenuPanel();
	private HelpPanel helpPanel = new HelpPanel();
	private DesignPanel designPanel = new DesignPanel();
	
	//stores tool user selected
	private Block selectedTool;
	
	//stores if mouse is pressed
	private boolean mousePressed = false;

	//constructor method
	public LevelDesignController() {
		
		//set starting panel as main menu panel
		frame.setPanel(mainMenuPanel);
		
		//setup listeners for the buttons on each panel
		//(switch to selected panel and play pop sound)
		
		//main menu panel
		mainMenuPanel.startButtonListener(e -> {
			frame.setPanel(designPanel);
			playSound(new File("sound/pop.wav"));
			});
		mainMenuPanel.helpButtonListener(e -> {
			frame.setPanel(helpPanel);
			playSound(new File("sound/pop.wav"));
			});
		
		//help panel
		helpPanel.backButtonListener(e -> {
			frame.setPanel(mainMenuPanel);
			playSound(new File("sound/pop.wav"));
			});
		
		//design panel
		designPanel.backButtonListener(e -> {
			frame.setPanel(mainMenuPanel);
			playSound(new File("sound/pop.wav"));
			});
		designPanel.newButtonListener(e -> {
			designPanel.newGrid();
			playSound(new File("sound/wipe.wav"));
			});
		
		//setup listeners for the buttons in the design panel's toolbar
		//loop through the buttons and assign a block object to each one
		for (int index = 0; index < designPanel.SELECT_WIDTH; index++) {
			int block = index;
			designPanel.selectButtonArrayListener(e -> {selectedTool = designPanel.blockArray[block];}, index);
		}
		
		//setup listeners for the labels in the design panel's design grid
		//loop through the labels and assign a mouse listener to each one
		for (int indexY = 0; indexY < designPanel.GRID_HEIGHT; indexY++)
			for (int indexX = 0; indexX < designPanel.GRID_WIDTH; indexX++) {
				int x = indexX;
				int y = indexY;
				designPanel.gridLabelArrayListener(setMouse(x, y), x, y);
			}
	}
	
	//set mouse method returns a mouse adapter with set events for each mouse action
	private MouseAdapter setMouse(int x, int y) {
		
		//return this mouse adapter
		return new MouseAdapter() {
			
			//play selected tool's sound and change clicked tile to selected block
			@Override
			public void mouseClicked(MouseEvent e) {
				playSound(selectedTool.getSound());
				designPanel.editTile(x, y, selectedTool.getImage());
			}
			
			//same as mouse clicked method, but only when there's a click and drag
			@Override
			public void mouseEntered(MouseEvent e) {
				if (mousePressed) {
					playSound(selectedTool.getSound());
					designPanel.editTile(x, y, selectedTool.getImage());
				}
			}
			
			//keep track of when the mouse is pressed and released
			@Override
			public void mousePressed(MouseEvent e) {
				mousePressed = true;
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				mousePressed = false;
			}
		};
	}
	
	//play sound method plays the sound from the given wav file
	//https://stackoverflow.com/questions/26305/how-can-i-play-sound-in-java
	private void playSound(File sound) {
		try {
			Clip clip = AudioSystem.getClip();
			clip.open(AudioSystem.getAudioInputStream(sound));
			clip.start();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}