package logic;

import java.util.Random;

import component.player.PlayerShip;
import enumerate.BossMoveSet;
import enumerate.Buff;
import enumerate.EventSpawn;
import enumerate.HoldingMoveSet;
import enumerate.SpawnPos;

public class GameUtil {

	public static final Random RANDOM = new Random();

	public static SpawnPos getRandomSpawnPos() {
		SpawnPos[] positions = SpawnPos.values(); // Get all enum values
		return positions[RANDOM.nextInt(positions.length)]; // Pick a random one
	}

	public static HoldingMoveSet getRandomHoldingMoveSet() {
		HoldingMoveSet[] positions = HoldingMoveSet.values(); // Get all enum values
		return positions[RANDOM.nextInt(positions.length)]; // Pick a random one
	}

	public static EventSpawn getRandomEventSpawn() {
		EventSpawn[] positions = EventSpawn.values(); // Get all enum values
		return positions[RANDOM.nextInt(positions.length)]; // Pick a random one
	}

	public static BossMoveSet getRandomBossMoveSet() {
		BossMoveSet[] moves = BossMoveSet.values();
		return moves[RANDOM.nextInt(moves.length)];
	}

	public static PlayerShip getRandomPlayerShip() {
		if (GameLogic.getPlayers().get(0) == GameLogic.getPlayers().get(1) && GameLogic.getPlayers().get(0) == null) {
			return GameLogic.getPlayers().get(RANDOM.nextInt(2));
		}
		for (PlayerShip p : GameLogic.getPlayers()) {
			if (p != null) {
				return p;
			}
		}
		return null;
	}

	public static Buff getRandomBuff() {
		Buff[] buffs = Buff.values();
		return buffs[RANDOM.nextInt(buffs.length)];
	}
}
