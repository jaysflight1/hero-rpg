package gameEntities;
import java.awt.Image;

public abstract class GameCharacter extends GameEntity {
	private int hp;
	private int mp;
	private int attackPower;
	private int attackAccuracy;

	public GameCharacter(String name, Image image, int hp, int mp, int attackPower, int attackAccuracy) {
		super(name, image);
		this.hp = hp;
		this.mp = mp;
		this.attackPower = attackPower;
		this.attackAccuracy = attackAccuracy;
	}

	public int getHp() {
		return hp;
	}

	public void setHp(int hp) {
		this.hp = hp;
	}

	public int getAttackPower() {
		return attackPower;
	}

	public void setAttackPower(int attackPower) {
		this.attackPower = attackPower;
	}

	public int getMp() {
		return mp;
	}

	public void setMp(int mp) {
		this.mp = mp;
	}

	public int getAttackAccuracy() {
		return attackAccuracy;
	}

	public String attack(GameCharacter adversary) {
		int randResult = (int)(Math.random()*100) + 1;
		if(randResult <= this.attackAccuracy) {
			adversary.setHp(Math.max(0, adversary.getHp() - this.attackPower));
			return this.getName() + " hits " + adversary.getName() + " for " + this.attackPower + " damage.";
		}
		return this.getName() + " attacks " + adversary.getName() + ", but misses.";
	}

	public String magicAttack(GameCharacter adversary) {
		if(mp < 3)
			return "Not enough magic points.";
		mp -= 3;
		int randResult = (int)(Math.random()*100) + 1;
		if(randResult <= this.attackAccuracy) {
			adversary.setHp(Math.max(0, adversary.getHp() - this.attackPower * 2));
			return this.getName() + " casts a spell and hits " + adversary.getName() + " for " + (this.attackPower * 2) + " damage.";
		}
		return this.getName() + " casts a spell at " + adversary.getName() + ", but misses.";
	}
}
