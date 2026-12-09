package gameEntities;

import entryBehaviors.*;

import java.awt.Image;

import javax.swing.ImageIcon;

public class Magician extends Enemy {
	static int magicianCount = 0;

	public Magician() {

		super("Magician", new ImageIcon("magician.gif").getImage(), 50, 50, 3, 40, 10);
		this.entryBehavior = EntryBehavior.FIGHT;
		magicianCount++;
	}

	@Override
	public String takeTurn(Hero hero) {
		if(hero.getMp() > 0 && Math.random() < 0.4) {
			int stolen = Math.min(2, hero.getMp());
			hero.setMp(hero.getMp() - stolen);
			return "Magician drains " + stolen + " magic points from " + hero.getName() + ".";
		}
		return attack(hero);
	}

}
