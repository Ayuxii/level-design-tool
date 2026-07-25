//declare package
package model;

//imports
import java.io.File;
import javax.swing.ImageIcon;

//block class
public class Block {

	//fields
	private String name;
	private boolean walkable;
	private int damage;
	private ImageIcon image;
	private File sound;
	
	//constructor method
	public Block(String name, boolean walkable, int damage, ImageIcon image, File sound) {
		super();
		this.name = name;
		this.walkable = walkable;
		this.damage = damage;
		this.image = image;
		this.sound = sound;
	}

	//getters and setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public boolean isWalkable() {
		return walkable;
	}

	public void setWalkable(boolean walkable) {
		this.walkable = walkable;
	}

	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}
	
	public ImageIcon getImage() {
		return image;
	}
	
	public void setImage(ImageIcon image) {
		this.image = image;
	}
	
	public File getSound() {
		return sound;
	}
	
	public void setSound(File sound) {
		this.sound = sound;
	}

	//to string method
	@Override
	public String toString() {
		return "Block [name=" + name + ", walkable=" + walkable + ", damage=" + damage + ", image=" + image + ", sound=" + sound + "]";
	}
}