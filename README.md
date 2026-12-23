# Game Kai

A space shooter in Java and JavaFX. Enemies arrive in waves, and a boss appears every five levels. Shoot them for points, and use the points to upgrade your bullets.

![Two players fight the monkey boss](docs/boss.png)

Final project for 2110215 Programming Methodology (CEDT, Chulalongkorn University), built by a team of four in 2025.

[Watch the gameplay video](https://youtu.be/z_moURPMulU)

## Play

You need Java 22 or later and the [JavaFX SDK](https://openjfx.io/). Download `GameKai_runnable.jar`, then run:

```bash
java --module-path /path/to/javafx-sdk/lib --add-modules javafx.controls -jar GameKai_runnable.jar
```

| Action | Player 1 | Player 2 |
|---|---|---|
| Move | `W` `A` `S` `D` | Arrow keys |
| Fire laser | `Space` | `L` |
| Pause | `Esc` | `Esc` |

The ship shoots by itself. The laser needs a beam, which you collect as a power-up.

You lose when your health or your score falls below zero. The score drops each time an enemy, a meteor or an enemy bullet gets past you.

To add a second player, type `spawn` during a game. It costs 100 points.

![A wave of bananas](docs/wave.png)

## Code

| Package | Contents |
|---|---|
| `application` | Start-up and sound |
| `component` | Player ship, enemies, bullets and power-ups, built on shared base classes |
| `logic` | Game state and the spawner |
| `gui` | Start, options, game and game-over screens |

Class diagrams are in [`Diagram`](Diagram).
