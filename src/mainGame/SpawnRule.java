package mainGame;

import java.util.function.Supplier;

import gameEntities.GameEntity;

class SpawnRule {
	private Supplier<? extends GameEntity> factory;
	private int count;

	SpawnRule(Supplier<? extends GameEntity> factory, int count) {
		this.factory = factory;
		this.count = count;
	}

	GameEntity create() {
		return factory.get();
	}

	int getCount() {
		return count;
	}
}
