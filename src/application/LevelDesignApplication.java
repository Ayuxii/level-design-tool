/* Name: Ayumi Ke
 * Date: June 13th 2025
 * Course Code: ICS4U1-03 Mr. Fernandes
 * Title: Final Summative Project - Level Design Tool
 * 
 * Description: An application that allows users to design level layouts. Useful for game directors who
 * 				want to show their artists and programmers what their final product should look like.
 * Features:
 * - a title, help and design screen
 * - a grid for users to place tiles on
 * - a selector for choosing assets
 * - place, change and remove blocks
 * - start new design/erase everything
 * - sound effects for each action
 * 
 * Major Skills:
 * - use of action and mouse listeners in an mvc file format
 * - storage of data in an object to optimize code conciseness
 * - use of arrays and variables to store grids and their data
 * - coding efficient methods that can be used by the controller
 * - playing sounds when the user interacts with the interface
 * 
 * Areas of Concern:
 * - user instructions are on the help panel (click help button)
 * - although the block object has walkable and damage values,
 * there is no option to test levels with a movable character
 */

//declare package
package application;

//level design application class
public class LevelDesignApplication {

	//main method
	public static void main(String[] args) {

		//create a new level design controller
		new controller.LevelDesignController();
	}
}