# Java Chess Engine & Swing GUI

A complete, zero-dependency Chess application built in pure Java. It features a rule-enforcing chess engine, a terminal interface using algebraic notation, and an interactive graphical user interface built with Java Swing.

## Screenshots

| Initial Board Setup | Active Gameplay & Selection | 
| ----- | ----- | 
|  ![Initial Board](docs/board_start.png) | ![Gameplay](docs/gameplay.png)  | 

## Key Features

* **Complete Chess Rule Engine (`com.ajedrez.modelo` & `piezas`):**

  * **Piece-Specific Move Validation:** Polymorphic movement rules for `Pawn`, `Tower`, `Knight`, `Bishop`, `Queen`, and `King` with collision and path-blocking detection.

  * **Special Rules:**

    * **Castling:** Kingside (`O-O`) and Queenside (`O-O-O`), verifying unmoved pieces, clear paths, and ensuring the King does not pass through or land on attacked squares.

    * **En Passant:** Full state tracking for double-step pawn advances and diagonal en passant captures.

    * **Pawn Promotion:** Interactive `JOptionPane` piece selection dialog in GUI mode and validated CLI prompt in console mode.

  * **King Safety & End-Game Detection:** Move simulation (`dejaReyEnJaque`) to prevent illegal self-checks, plus automatic detection of **Check**, **Checkmate**, **Stalemate**, and the **50-move draw rule**.

* **Dual Interface Design:**

  * **Graphical Mode (`MainGUI`):** 8×8 custom `JButton` grid (`CasillaDePieza`), smooth-scaled PNG piece sprites (`64x64`), active square highlighting (`#F6F669`), instant piece re-selection, dynamic turn/check status in the window title, and modal dialogs for game-ending events.

  * **Console Mode (`Main`):** Lightweight ASCII board supporting standard algebraic input (`e2 e4`, `o-o`, `o-o-o`).

* **Zero External Dependencies:** Built 100% with the standard JDK (`javax.swing`, `java.awt`, `java.util`).

## Project Architecture

```
Chess-Java-main/
├── docs/
│   └── screenshots/                # README preview images
└── src/
    └── com/ajedrez/
        ├── Main.java               # Console game loop & CLI entry point
        ├── MainGUI.java            # Swing GUI entry point
        ├── modelo/
        │   ├── Color.java          # Enum for piece & player colors (BLANCO, NEGRO)
        │   └── Tablero.java        # Core board state, move validation, check/mate engine
        ├── piezas/
        │   ├── Pieza.java          # Abstract base class & path-checking utilities
        │   ├── Pawn.java
        │   ├── Tower.java
        │   ├── Knight.java
        │   ├── Bishop.java
        │   ├── Queen.java
        │   └── King.java
        ├── ressources/             # Piece sprites (pw.png, pb.png, nfw.png, kw.png, etc.)
        ├── utils/
        │   └── ChessUtils.java     # Algebraic notation parser & input sanitizer
        └── vista/
            ├── CasillaDePieza.java # Custom JButton representing a board square
            └── TableroGrafico.java # Main Swing JFrame & event controller

```

## Getting Started

### Prerequisites

* **JDK 17** or higher installed (`java -version`).

### Compile & Run from Terminal

1. **Clone the repository:**

   ```
   git clone https://github.com/RediSlayer/Chess-java.git
   cd Chess-Java
   
   ```

2. **Compile the source files and copy sprites:**

   ```
   mkdir -p out/com/ajedrez/ressources
   javac -d out src/com/ajedrez/*.java src/com/ajedrez/modelo/*.java src/com/ajedrez/piezas/*.java src/com/ajedrez/utils/*.java src/com/ajedrez/vista/*.java
   cp src/com/ajedrez/ressources/*.png out/com/ajedrez/ressources/
   
   ```

3. **Run the Graphical Interface (Swing):**

   ```
   java -cp out com.ajedrez.MainGUI
   
   ```

4. **Or run the Console Interface:**

   ```
   java -cp out com.ajedrez.Main
   
   ```

## Roadmap

* \[ \] Highlight legal destination squares upon selecting a piece

* \[ \] Move history panel (PGN / algebraic log) & Undo/Redo stack

* \[ \] Captured pieces sidebar & material advantage counter

* \[ \] FEN string import/export

* \[ \] UCI protocol integration with Stockfish for AI opponent & move analysis

* \[ \] Multiplayer mode

## License

This project is open source and available under the [MIT License](LICENSE).
