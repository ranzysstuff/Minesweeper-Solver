# Minesweeper Solver
This is a minesweeper board solver to determine if boards/board states are solvable or unsolvable.

## The Problem
When playing minesweeper, I will sometimes lose or get stuck on a board and go to sleep wondering if I got stuck because the board needed a guess, or because I couldn't find the way forwards. This will allow me to check if any board is truly solvable without a guess. 

## How to use
- Clone repo
- Compile minesweeperSolver with java
- Run minesweeperSolver
- Generate a board (type 'generate')
- Check if the board is solvable (type 'check')
- To see a list of commands, type 'help' in the program

## Demo
https://www.youtube.com/watch?v=hL-skTjnuO0

## MVP
- [x] Board generation
- [x] Board creation (manually)
- [x] Solve all boards that can be solved
- [x] Determine if a board is possible or not without guessing

## Future plans
- [x] No guess board generation from parameters
- [ ] Multiple solvers running on the same board with multithreading
- [ ] Board saving
- [ ] Speed tests
- [ ] Different solver strategies 

## How It Works
### Overview
The solver uses two distinct stategies in tandem to solve boards cleanly. The first stategy is the basic minesweeper rules. The second strategy is brute force. The solver will do passes of basic rules until nothing has changed, then it will do a brute force pass. If anything changed from the brute force pass, it will go back to doing basic rule passes. If nothing changed, it will look at its flags placed count and tiles uncovered count and decide if the board is solved. If flags placed equals the mine count or tiles uncovered equals the size of the board minus mine count then the board is deemed solvable without guessing, otherwise, it is not solvable without guessing.

### Basic Solver Rules
It finds an adjusted number of each tile. This is found by taking the actual number of the tile and subtracting by the number of surrounded flags. If the adjusted number equals zero, all uncovered and unflagged tiles around the tile are safe. If the adjusted number equals the amount of uncovered tiles around the tile, all of those tiles are mines. Otherwise, it is uncertain. These two rules are able to determine most simple/easy boards on their own. When a board is larger or has denser mine counts, the brute force passes become necessary. 

### Brute Force Pass
The brute force pass starts by finding the frontier tiles of the board. The frontier tiles are all the tiles adjacent to uncovered tiles. These are the tiles on the board that have information to deduce safe/mine. Then, it loops through every possiblity of mine combinations for the frontier tiles, skipping and throwing out invalid combinations. A combination is deemed invalid if the number of mines exceeds minecount or if each tile doesn't have the correct amount of mines surrounding it. Each time a valid combination is discovered, the mine positions are noted and the amount of valid combinations is increased. After all combinations are checked, each frontier tile is examined. If a frontier tile was a mine in every valid combination, that tile is flagged. If a frontier tile was safe in every valid combination, that tile is uncovered. If a brute force pass doesn't change anything, it moves on to conclude and decide if the board is solvable without guessing by checking if the board is fully solved. If something is changed, the program returns to basic rules.

### Generate No Guess
The command 'generate no guess' generates a board that is guarenteed to be solvable without guessing. It generates random boards with the given parameters until a board is deemed solvable. 

### Current limitations
Because the brute force pass checks every mine combination of the frontier mines with minimal optimization, on medium-large boards, the program can take obscene amounts of time to solve. This can be remedied in the future with a few different strategies. 

### Tech Stack
- Java
- Java ArrayList
- Java LinkedHashSet