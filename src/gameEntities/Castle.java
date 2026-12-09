package gameEntities;

import entryBehaviors.*;
import javax.swing.ImageIcon;

public class Castle extends GameEntity {

	public Castle() {
		super("Castle", new ImageIcon("castle.jpg").getImage());
		this.entryBehavior = EntryBehavior.WIN;
	}

}
