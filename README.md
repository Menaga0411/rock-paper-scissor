# Stone Paper Scissors

A simple command-line Stone-Paper-Scissors game written in Java. Play against the computer (AI), which picks its move randomly each round.

## Features

- Play against a randomly choosing computer opponent
- Simple menu-based input (1, 2 or 3)
- Shows both your choice and the AI's choice each round
- Replay as many rounds as you like without restarting

## Requirements

- Java Development Kit (JDK) 8 or higher

Check your installation:

```bash
java -version
javac -version
```

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>
```

### 2. Compile

```bash
javac stonepaperscissors.java
```

### 3. Run

```bash
java stonepaperscissors
```

## How to Play

1. Run the program.
2. Enter a number for your move:

   | Input | Move     |
   |-------|----------|
   | 1     | Stone    |
   | 2     | Paper    |
   | 3     | Scissors |

3. The AI picks its move, and the result is shown.
4. Enter `1` to play again or `0` to quit.

## Rules

- Stone beats Scissors
- Scissors beats Paper
- Paper beats Stone
- Same choice on both sides is a draw

## Sample Output

```
Welcome to stone paper sciccors Game!
1.stone
2.paper
3.sciccors
enter your choice:
2
your choice is2
Ai selected1
your choice:paper
Aichoice:stone
congratulations you win!
play again?1.yes 0.no
0
Thanks for playing!
```

## Project Structure

```
.
├── stonepaperscissors.java
└── README.md
```

## Possible Improvements

- Validate input (reject numbers other than 1-3 and non-numeric input)
- Keep a running score across rounds
- Fix spelling of "scissors" in the on-screen text
- Add a best-of-N mode

## License

This project is open source and available under the [MIT License](LICENSE).
