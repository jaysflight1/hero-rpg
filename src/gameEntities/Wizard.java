package gameEntities;

import entryBehaviors.*;
import javax.swing.ImageIcon;

public class Wizard extends Enemy {
	static int wizardCount = 0;

	public Wizard() {

		super("Wizard", new ImageIcon("wizard.gif").getImage(), 25, 100, 10, 50, 5);

		this.entryBehavior = EntryBehavior.FIGHT;

		wizardCount++;
	}

	@Override
	public String takeTurn(Hero hero) {
		if(getMp() >= 3 && Math.random() < 0.5)
			return magicAttack(hero);
		return attack(hero);
	}

}
