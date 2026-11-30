# Forbidden Desert — Java Board Game

A Java/Swing implementation inspired by the cooperative board game *Forbidden Desert* (Le Désert interdit), developed as a university project at Université Paris-Saclay by **Arnaud Nguyen and Raphaël Rabuteau**.

Players work together to recover four machine parts and escape the desert while managing water supplies, shifting tiles and accumulating sand.

## Features

- Local cooperative gameplay for 2–4 players on a randomly generated 5 × 5 board.
- Seven tile types, including oases, tunnels, clue tiles and a launch pad.
- Turn-based action system with movement, digging, exploration and part collection.
- Random storm events: wind (80%), heat wave (10%) and storm intensification (10%).
- Clue-based discovery of machine parts and selection between accessible tunnels.
- Swing interface displaying the board, player inventories, water levels, storm level and remaining actions.
- Victory and defeat conditions.

## Technical design

The project uses object-oriented programming and an MVC-inspired design. The view and controller responsibilities overlap in `Fenetre`.

| Component | Responsibility |
|---|---|
| `Desert` | Board state, random events, turns and game rules |
| `Zone` and subclasses | Tile behavior and accessibility |
| `Joueur` / `JoueurQuelconque` | Player state and movement |
| `PieceMachine` | Collectible machine parts |
| `VueDesert` | Custom board rendering |
| `Fenetre` | Swing interface and event handling |
| `MenuDemarrage` / `Modele` | Player selection and application entry point |

## Run locally

Requires a JDK (Java 17 or newer recommended) and a graphical desktop environment. No external Java libraries are required. Compilation verified with JDK 21.

From the repository root, run:

```sh
javac -encoding UTF-8 -d out src/*.java
java -cp out Modele
```

Keep the working directory at the repository root so the relative `images/` paths resolve correctly. Select the number of players in the startup menu and click **Demarrer**.

## Project structure

```text
forbidden-desert-java/
├── src/       # 18 Java source files
├── images/    # 20 graphical resources
├── lib/       # Reserved for libraries (currently empty)
├── docs/      # Original French project notes
├── .gitignore
└── README.md
```

## Known limitations

- Players currently use a generic role; specialized roles are not implemented.
- Water-sharing controls are present but not fully implemented.
- A discovered machine part may appear on the storm tile, as documented in the original project notes.
- This is the original academic version, not a fully polished recreation of the commercial game. Full gameplay has not been regression-tested.

## Authors and credits

- Arnaud Nguyen — co-developer
- Raphaël Rabuteau — co-developer
- Quentin Alves — assistance with parts of the Swing interface and debugging, as credited in the [original French README](docs/original-readme.txt).

This is an unofficial educational project, not affiliated with the original board game's publisher. Rights to the original game and any third-party graphical assets remain with their respective holders. Redistribution permissions for the supplied images have not been verified; confirm them and the co-authors' agreement before making the repository public.
