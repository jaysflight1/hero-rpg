package gameEntities;

import entryBehaviors.*;
import java.awt.Image;

public abstract class GameEntity {

	private String name;
	private Image image;
	protected EntryBehavior entryBehavior;

	public GameEntity(String name, Image image) {
		this.name = name;
		this.image = image;
	}

	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Image getImage() {
		return image;
	}

	public EntryBehavior getEntryType() {
		return entryBehavior;
	}

	public String toString() {
		return name;
	}

}
