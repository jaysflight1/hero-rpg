package mainGame;

import gameEntities.*;
import java.util.Random;

import entryBehaviors.EntryBehavior;

public class OverworldData {
	private GamePanel view;
	private int herosCurrRow = 0, herosCurrCol = 0;
	private Hero hero = new Hero();
	private Enemy currentEnemy;
	private int enemyRow, enemyCol;
	private boolean gameOver = false;

	private GameEntity[][] gameEntities;

	public OverworldData(String heroName) {
		this(heroName, new Random());
	}

	public OverworldData(String heroName, long seed) {
		this(heroName, new Random(seed));
	}

	private OverworldData(String heroName, Random random) {
		if(heroName != null) hero.setName(heroName);
		gameEntities = new WorldMapGenerator(random).generate(hero);
	}

	public void movePlayer(Direction direction) {
		if(gameOver || currentEnemy != null) return;
		int nextRow = herosCurrRow, nextCol = herosCurrCol;
		if(direction == Direction.LEFT) nextCol--;
		else if(direction == Direction.RIGHT) nextCol++;
		else if(direction == Direction.UP) nextRow--;
		else if(direction == Direction.DOWN) nextRow++;
		else return;

		if(nextRow < 0 || nextRow >= gameEntities.length || nextCol < 0 || nextCol >= gameEntities[0].length)
			return;
		GameEntity entityOccupyingSpace = gameEntities[nextRow][nextCol];
		if(entityOccupyingSpace.getEntryType() == EntryBehavior.NO_ENTRY) return;
		if(entityOccupyingSpace.getEntryType() == EntryBehavior.FIGHT) {
			fight((Enemy)entityOccupyingSpace, nextRow, nextCol);
			return;
		}
		if(entityOccupyingSpace.getEntryType() == EntryBehavior.WIN) {
			gameOver = true;
			view.showEnding("You reached the castle and saved your people. Victory!");
			return;
		}
		moveHero(nextRow, nextCol);
	}

	private void moveHero(int row, int col) {
		gameEntities[herosCurrRow][herosCurrCol] = new OpenSpace();
		herosCurrRow = row;
		herosCurrCol = col;
		gameEntities[row][col] = hero;
		view.repaint();
	}

	public void fight(Enemy enemy, int row, int col) {
		currentEnemy = enemy;
		enemyRow = row;
		enemyCol = col;
		view.showBattle(enemy);
	}

	public void attackEnemy(boolean useMagic) {
		if(currentEnemy == null || gameOver) return;
		if(useMagic && hero.getMp() < 3) return;
		String result = useMagic ? hero.magicAttack(currentEnemy) : hero.attack(currentEnemy);
		view.addBattleMessage(result);
		if(currentEnemy.getHp() <= 0) {
			int experience = currentEnemy.getExperienceGiven();
			hero.setExperiencePoints(hero.getExperiencePoints() + experience);
			boolean leveledUp = false;
			while(hero.getExperiencePoints() >= hero.getLevel() * 10) {
				hero.setLevel(hero.getLevel() + 1);
				hero.setHp(hero.getHp() + 20);
				hero.setMp(hero.getMp() + 3);
				hero.setAttackPower(hero.getAttackPower() + 2);
				leveledUp = true;
			}
			moveHero(enemyRow, enemyCol);
			currentEnemy = null;
			view.updateStatsPanel();
			String message = "You defeated the enemy and gained " + experience + " experience points.";
			if(leveledUp) message += "\nYou reached level " + hero.getLevel() + "!";
			view.showBattleVictory(message);
			return;
		}
		view.addBattleMessage(currentEnemy.takeTurn(hero));
		view.updateStatsPanel();
		view.updateBattle();
		if(hero.getHp() <= 0) {
			gameOver = true;
			currentEnemy = null;
			view.showEnding(hero.getName() + " has lost all his energy. Game over!");
		}
	}

	public void registerView(GamePanel panel) {
		view = panel;
	}

	public Hero getHero() {
		return hero;
	}

	public GameEntity[][] getGameEntities() {
		return gameEntities;
	}

	public int getNumColsInGameWorld() {
		return gameEntities[0].length;
	}

	public int getNumRowsInGameWorld() {
		return gameEntities.length;
	}

}
