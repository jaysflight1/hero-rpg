package gameEntities;

import entryBehaviors.*;
import javax.swing.ImageIcon;

public class OpenSpace extends GameEntity {

	public OpenSpace() {
		super("Open Space", new ImageIcon("grass.gif").getImage());
		this.entryBehavior = EntryBehavior.DO_NOTHING;
	}

}
