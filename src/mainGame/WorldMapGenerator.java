package mainGame;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import gameEntities.*;

class WorldMapGenerator {
	private Random random;
	private int rows = 20, cols = 20;

	WorldMapGenerator(Random random) {
		this.random = random;
	}

	GameEntity[][] generate(Hero hero) {
		GameEntity[][] map = new GameEntity[rows][cols];
		for(int row = 0; row < rows; row++) {
			for(int col = 0; col < cols; col++) {
				map[row][col] = new OpenSpace();
			}
		}

		map[0][0] = hero;
		map[rows - 1][cols - 1] = new Castle();

		List<SpawnRule> spawns = Arrays.asList(
			new SpawnRule(Tree::new, 30),
			new SpawnRule(Water::new, 24),
			new SpawnRule(Slime::new, 20),
			new SpawnRule(Wolf::new, 10),
			new SpawnRule(Wizard::new, 6),
			new SpawnRule(Magician::new, 6)
		);

		for(SpawnRule spawn : spawns) {
			for(int i = 0; i < spawn.getCount(); i++) {
				int row, col;
				do {
					row = random.nextInt(rows - 2) + 1;
					col = random.nextInt(cols - 2) + 1;
				} while(!(map[row][col] instanceof OpenSpace));
				map[row][col] = spawn.create();
			}
		}
		return map;
	}
}
