# TicTacToeTue 🎮
 
A Java-based Tic-Tac-Toe game with a custom game mode that was built as a group assignment project.
 
## Features
 
- **Player vs Player** — Two players take turns on the same machine
- **Player vs Computer** — Play against a basic AI opponent
- **TicTacToeTue Mode** — A custom mega variant (see below)
- GUI built with Java Swing
## TicTacToeTue Mode
 
TicTacToeTue is a custom game mode that expands classic Tic-Tac-Toe into a **3×3 grid of 3×3 subgrids** — a 9×9 board in total. Each subgrid is its own independent Tic-Tac-Toe game. Win enough subgrids to claim victory on the mega board.
 
## How to Run
 
> Requires **Java JDK** installed on your machine.
 
### Option 1 — BlueJ (recommended)
1. Open BlueJ
2. Open the project folder (`File > Open Project`)
3. Right-click `TicTacToeTueMainMenu` → `void main(String[] args)` → OK
### Option 2 — Command line
```bash
javac TicTacToeTueMainMenu.java
java TicTacToeTueMainMenu
```
 
## Project Structure
 
| File | Description |
|------|-------------|
| `TicTacToeTueMainMenu.java` | Entry point / main menu |
| `TicTacToeTuePlayers.java` | Player vs Player mode |
| `TicTacToeTueComputer.java` | Player vs Computer mode |
| `TicTacToeMainMenu.java` | Classic mode entry |
| `TicTacToePlayers.java` | Classic PvP |
| `TicTacToeComputer.java` | Classic PvC |
| `HowToPlay.java` | In-game instructions |
| `HOW TO PLAY/` | How-to-play assets/text |
 
## Authors
 
Group assignment — Universiti Teknologi MARA
[@asypyy](https://github.com/asypyy)
 
## Built With
 
- Java (Swing / AWT)
- BlueJ IDE
 