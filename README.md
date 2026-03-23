# Battleship Game (Java Console)

A classic console-based Battleship game written in Java. Play against the computer on a 10x10 grid, place your ships, and try to sink all enemy ships before yours are sunk!

## Features

- **Turn-based gameplay:** Player vs Computer
- **10x10 ocean grid:** Place your ships and attack by coordinates
- **Clear map display:** Uses intuitive symbols and a legend for easy understanding
- **Input validation:** Prevents invalid or duplicate moves
- **Win/loss detection:** Game ends when all ships of one side are sunk

## Symbols Legend

| Symbol | Meaning                  |
|--------|--------------------------|
| @      | Your Ship                |
| X      | Your Ship Sunk           |
| !      | Computer Ship Sunk       |
| #      | Miss                     |
| +      | Empty                    |

## How to Play

1. **Clone the repository:**
   ```sh
   git clone https://github.com/yourusername/battleship-java.git
   cd battleship-java
   ```
2. **Compile the code:**
   ```sh
   javac src/BattleShip.java
   ```
3. **Run the game:**
   ```sh
   java -cp src BattleShip
   ```
4. **Follow the prompts:**  
   - Place your ships by entering coordinates.
   - Take turns attacking by entering target coordinates.
   - The game ends when all ships of one side are sunk.

## Example Map

```
Legend: @ = Your Ship   X = Your Ship Sunk   ! = Computer Ship Sunk   # = Miss   + = Empty
    0  1  2  3  4  5  6  7  8  9 
 0  +  +  +  +  +  +  +  +  +  + 
 1  +  @  +  +  +  +  +  +  +  + 
 2  +  +  +  +  +  +  +  +  +  + 
 3  +  +  +  +  +  +  +  +  +  + 
 4  +  +  +  +  +  +  +  +  +  + 
 5  +  +  +  +  +  +  +  +  +  + 
 6  +  +  +  +  +  +  +  +  +  + 
 7  +  +  +  +  +  +  +  +  +  + 
 8  +  +  +  +  +  +  +  +  +  + 
 9  +  +  +  +  +  +  +  +  +  + 
```

## Project History

- Originally developed in 2021 as a Java learning project.
- Updated in 2026 for improved code clarity, readability, and display.

## License

This project is provided for educational purposes.  
Feel free to use, modify, and share!
