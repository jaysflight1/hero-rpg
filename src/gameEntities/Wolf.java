package gameEntities;

import entryBehaviors.*;
import javax.swing.ImageIcon;

public class Wolf extends Enemy {
	static int wolfCount = 0;

	public Wolf() {

		super("Wolf", new ImageIcon("wolf.gif").getImage(), 40, 0, 14, 50, 10);

		this.entryBehavior = EntryBehavior.FIGHT;
		wolfCount++;
	}

	@Override
	public String takeTurn(Hero hero) {
		String result = attack(hero);
		if(hero.getHp() > 0 && Math.random() < 0.25)
			result += "\n" + attack(hero);
		return result;
	}

}
