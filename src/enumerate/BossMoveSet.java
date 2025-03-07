package enumerate;

public enum BossMoveSet {
	SIDE_TO_SIDE, // Moves left and right
	WAVE, // Moves in a sine wave pattern
	CHASE_PLAYER, // Moves toward the player
	RANDOM_JUMP, // Jumps between random positions
	KILL_PLAYER
}