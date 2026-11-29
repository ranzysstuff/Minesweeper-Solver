import java.util.ArrayList;
import java.util.LinkedHashSet;

private boolean[][] mines = new boolean[1][1];
private int[][] nums = new int[1][1];
private int startingX = 0;
private int startingY = 0;
private int mineAmount;
private boolean madeBoard = false;
void main() {
    String input="";
    IO.println("Welcome to the minesweeperSolver!\nType 'help' for a list of commands");
    while (!input.equals("quit")) {
        input = IO.readln();

        //help
        if(input.equals("help"))
            IO.println("generate -> do this first to make a board \n" +
                    "generate no guess -> makes a board that doesnt have any guessing to begin with \n" +
                    "place -> open the manual mine placer menu \n" +
                    "view -> print the full board\n" +
                    "check -> check if board is solvable without guessing\n" +
                    "quit -> exit program");

        //generate a random board from parameters
        else if(input.equals("generate")){
            try {
                //get parameters
                IO.print("width: ");
                int width = Integer.parseInt(IO.readln());
                if (width < 0) {
                    IO.println("width not valid");
                    continue;
                }

                IO.print("height: ");
                int height = Integer.parseInt(IO.readln());
                if (height < 0) {
                    IO.println("height not valid");
                    continue;
                }

                //catch boards that are too small to have starting tile be 0
                if (height * width <= 9) {
                    IO.println("board is too small");
                    continue;
                }

                IO.print("mine amount: ");
                int mineAmountNew = Integer.parseInt(IO.readln());
                //width * height - 9 is the minimum size to make sure the starting space can be 0
                if (mineAmountNew < 0 || mineAmountNew > width * height - 9) {
                    IO.println("mine amount not valid");
                    continue;
                }

                IO.print("starting x: ");
                int startingXNew = Integer.parseInt(IO.readln());
                if (startingXNew < 0 || startingXNew >= width) {
                    IO.println("starting x not valid");
                    continue;
                }

                IO.print("startingY: ");
                int startingYNew = Integer.parseInt(IO.readln());
                if (startingYNew < 0 || startingYNew >= height) {
                    IO.println("starting y not valid");
                    continue;
                }
                //assign the new values
                mineAmount = mineAmountNew;
                startingX = startingXNew;
                startingY = startingYNew;

                //generate board
                mines = placeMines(width, height, mineAmount, startingX, startingY);
                madeBoard = true;
            } catch (Exception e) {
                IO.println("invalid");
                continue;
            }

            //recalibrate nums
            nums = getNums(mines);
        }

        //makes a board that doesn't have any guessing to begin with
        else if (input.equals("generate no guess")) {
            try {
                //get parameters
                IO.print("width: ");
                int width = Integer.parseInt(IO.readln());
                if (width < 0) {
                    IO.println("width not valid");
                    continue;
                }

                IO.print("height: ");
                int height = Integer.parseInt(IO.readln());
                if (height < 0) {
                    IO.println("height not valid");
                    continue;
                }

                //catch boards that are too small to have starting tile be 0
                if (height * width <= 9) {
                    IO.println("board is too small");
                    continue;
                }

                IO.print("mine amount: ");
                int mineAmountNew = Integer.parseInt(IO.readln());
                //width * height - 9 is the minimum size to make sure the starting space can be 0
                if (mineAmountNew < 0 || mineAmountNew > width * height - 9) {
                    IO.println("mine amount not valid");
                    continue;
                }

                IO.print("starting x: ");
                int startingXNew = Integer.parseInt(IO.readln());
                if (startingXNew < 0 || startingXNew >= width) {
                    IO.println("starting x not valid");
                    continue;
                }

                IO.print("startingY: ");
                int startingYNew = Integer.parseInt(IO.readln());
                if (startingYNew < 0 || startingYNew >= height) {
                    IO.println("starting y not valid");
                    continue;
                }

                //assign the new values
                mineAmount = mineAmountNew;
                startingX = startingXNew;
                startingY = startingYNew;

                //generate board
                mines = placeMines(width, height, mineAmount, startingX, startingY);
                madeBoard = true;


                boolean solvable = false;
                int boardNumber = 0;

                //keep generating boards until one is solvable
                while (!solvable) {
                    IO.println("generating new board...");
                    boardNumber++;
                    mines = placeMines(width, height, mineAmount, startingX, startingY);
                    IO.println("checking board...");
                    solvable = solve(mines, startingX, startingY, mineAmount, false);
                    if (solvable) {
                        IO.println("board number " + boardNumber + " is solvable!");
                    } else {
                        IO.println("board number " + boardNumber + " isn't solvable, generating another...");
                    }
                }
            } catch (Exception e) {
            IO.println("invalid");
            continue;
            }
            madeBoard = true;
            //recalibrate nums
            nums = getNums(mines);
        }

        //print board
        else if(input.equals("view")) {
            if (!madeBoard) {
                IO.println("generate board first");
                continue;
            }
            int x = 0;
            int y = 0;
            while(y < mines[0].length){
                x=0;
                while(x < mines.length){
                    if(mines[x][y]) IO.print("#");
                    else {
                        IO.print(nums[x][y]);
                    }
                    x++;
                    IO.print(" ");
                }
                IO.print("|\n");
                y++;
            }
        }

        //check if the current board is solvable
        else if(input.equals("check")) {
            if (!madeBoard) {
                IO.println("generate board first");
                continue;
            }
            solve(mines, startingX, startingY, mineAmount, true);
        }

        //manual mine placer
        else if(input.equals("place")) {
            if (!madeBoard) {
                IO.println("generate board first (you can generate a board without mines to start)");
                continue;
            }
            while(!input.equals("quit")) {
                try {
                    //x value or quit
                    IO.println("type x value of mine or type 'quit' to return to menu");
                    input = IO.readln();
                    if (input.equals("quit")) {
                        break;
                    }
                    int x = Integer.parseInt(input);
                    if (x < 0 || x >= mines.length) {
                        IO.println("x value not valid");
                        continue;
                    }

                    //y value
                    IO.println("type y value");
                    input = IO.readln();
                    int y = Integer.parseInt(input);
                    if (y < 0 || y >= mines[0].length) {
                        IO.println("y value not valid");
                        continue;
                    }

                    //only increase mine amount if tile isnt already a mine
                    if(!mines[x][y]) {
                        mineAmount++;
                        mines[x][y] = true;
                        IO.println("mine added!");
                    } else {
                        IO.println("already a mine");
                    }
                } catch (Exception e) {
                    IO.println("invalid");
                }
            }
            //set input to not equal 'quit' so the program doesnt shut off after placing mines
            input = "";
            //recalibrate nums
            nums = getNums(mines);
        }

        //quit. doesnt need to do anything, loop closes itself
        else if(input.equals("quit")) {
            IO.println("thank you for using minesweeperSolver, happy sweeping!");
        }
        else {
            IO.println("invalid command, type 'help' for list of commands");
        }

    }
}

//takes width, height, minesAmount, starting cords and makes a randomized mine layout
boolean[][] placeMines(int width, int height, int mineAmount, int startingX, int startingY) {
    boolean[][] runningMines = new boolean[width][height];
    Random rand = new Random();

    while (mineAmount > 0) {
        int x = rand.nextInt(width);
        int y = rand.nextInt(height);
        //check if this spot is next to the starting location
        boolean nextToStart = ((x>=startingX-1&&x<=startingX+1) && (y>=startingY-1&&y<=startingY+1));
        if(!runningMines[x][y] && !nextToStart) {
            runningMines[x][y] = true;
            mineAmount--;
        }
    }

    return runningMines;
}

//takes a mine layout and generates numbers
int[][] getNums(boolean[][] mines) {
    int[][] runningNums = new int[mines.length][mines[0].length];
    int x = 0;
    int y = 0;

    while(y < mines[0].length) {
        x=0;
        while(x < mines.length) {
            if(mines[x][y]) {
                x++;
                continue;
            }

            //add 1 for each mine adjacent to tile in any direction
            int num = 0;
            if(x > 0 && y > 0) num += ((mines[x-1][y-1]) ? 1 : 0);
            if(y > 0) num += ((mines[x][y-1]) ? 1 : 0);
            if(y>0 && x < mines.length-1) num += ((mines[x+1][y-1]) ? 1 : 0);
            if(x < mines.length-1) num += ((mines[x+1][y]) ? 1 : 0);
            if(x > 0) num += ((mines[x-1][y]) ? 1 : 0);
            if(y< mines[x].length-1 && x < mines.length-1) num += ((mines[x+1][y+1]) ? 1 : 0);
            if(y< mines[x].length-1 ) num += ((mines[x][y+1]) ? 1 : 0);
            if(y< mines[x].length-1 && x >0) num += ((mines[x-1][y+1]) ? 1 : 0);
            runningNums[x][y]=num;
            x++;
        }
        y++;
    }
        return runningNums;
}
boolean solve(boolean[][] mines, int startingX, int startingY, int mineAmount, boolean printMessages) {
    int[][] nums = getNums(mines);
    boolean[][] uncovered = new boolean[mines.length][mines[0].length];
    int tilesUncovered = 0;
    boolean[][] flags = new boolean[mines.length][mines[0].length];
    int flagsPlaced = 0;
    boolean changed = true;
    int basicRulePass;
    int bruteForcePass = 0;

    //uncover starting position
    uncovered[startingX][startingY] = true;
    tilesUncovered++;

    //if starting position is a mine or, board is unsolvable
    if (mines[startingX][startingY]) {
        if (printMessages) IO.println("Board is not solvable without guessing");
        return false;
    }
    /*
    * repeat basic rules until unchanged
    * then go to brute force
    * if something changed, back to basic rules, if not, conclude
    */
    while(changed) {
        basicRulePass = 0;
        //if the surrounding spots of a cell are all mines or all empty, mark them as such
        while (changed) {
            basicRulePass++;
            changed = false;
            for (int x = 0; x < uncovered.length; x++)
                for (int y = 0; y < uncovered[0].length; y++) {
                    if (uncovered[x][y]) {
                        //get the surrounding tiles (within bounds of board)
                        Pos[] surroundings = surrounding(x, y, uncovered.length, uncovered[0].length);

                        //find adjusted num (num - flags)
                        int adjustedNum = nums[x][y];
                        for (Pos p : surroundings) {
                            if (flags[p.x][p.y]) adjustedNum--;
                        }

                        //get the untouched surrounding tiles
                        ArrayList<Pos> realSurroundings = new ArrayList<>();
                        for (Pos p : surroundings) {
                            if (!uncovered[p.x][p.y] && !flags[p.x][p.y]) realSurroundings.add(p);
                        }

                        //surrounding covered tiles are safe
                        if (adjustedNum == 0) {
                            for (Pos p : realSurroundings) {
                                uncovered[p.x][p.y] = true;
                                changed = true;
                                tilesUncovered++;
                            }
                        }

                        //surrounding covered tiles are mines
                        if (adjustedNum == realSurroundings.size()) {
                            for (Pos p : realSurroundings) {
                                flags[p.x][p.y] = true;
                                changed = true;
                                flagsPlaced++;
                            }
                        }
                    }

                }
            if (printMessages) {
                if (bruteForcePass > 0) {
                    if (changed) {
                        IO.println("Brute force pass " + bruteForcePass + ", Basic rule pass " +
                                basicRulePass + ": Changed board, continuing...");
                    } else {
                        IO.println("Brute force pass " + bruteForcePass + ", Basic rule pass " +
                                basicRulePass + ": Didn't change board, running brute force pass...");
                    }
                } else {
                    if (changed) {
                        IO.println("Basic rule pass " +
                                basicRulePass + ": Changed board, continuing...");
                    } else {
                        IO.println("Basic rule pass " +
                                basicRulePass + ": Didn't change board, running brute force pass...");
                    }
                }
            }
        }

        //brute force
        {
            bruteForcePass++;
            changed = false;
            Pos[] frontier = findFrontier(uncovered, flags);
            int n = frontier.length;
            int[] mineTally = new int[frontier.length];
            int validLayouts = 0;
            boolean[] isMine = new boolean[n];

            //if the frontier mines are the last remaining covered mines (used for solving with minecount)
            boolean ifLastMines = false;

            //if the frontier is too big, this part will take forever and stall the whole program
            if (n > 25) {
                IO.println("warning, frontier is too large and program will likely stall for a while");
            }

            /*
            * this is checking if the frontier mines are the last mines that havent been checked
            * it checks if frontier size is equals to total titles on the board - tiles already uncovered - flags
            */
            if (frontier.length == mines.length * mines[0].length - tilesUncovered - flagsPlaced) {
                ifLastMines = true;
            }
            //find the tiles adjacent to frontier and uncovered
            Set<Pos> activeTiles = new LinkedHashSet<>();
            for (Pos p : frontier) {
                for (int x = p.x - 1; x <= p.x + 1; x++)
                    for (int y = p.y - 1; y <= p.y + 1; y++) {
                        if (x >= 0 && x < uncovered.length && y >= 0 && y < uncovered[0].length)
                            if (uncovered[x][y]) activeTiles.add(new Pos(x, y));
                    }
            }

            /*
            * find each possible mine layout of the frontier mines
            * loops for the amount of possible layouts (1L << n) means 2^n which is the number of possible layouts
            */
            for (long layout = 0; layout < (1L << n); layout++) {
                int minesInLayout = 0;
                /*
                * loop through each frontier mine and examine the cooresponding bit
                * if the bit is 1, its a mine, if the bit is 0, its safe
                * (layout >> i) slides the bits to the right by i, & 1 keeps only the last digit
                */
                for (int i = 0; i < n; i++) {
                    isMine[i] = ((layout >> i) & 1) == 1;
                    if (isMine[i]) minesInLayout++;
                }

                //make sure it doesnt go over the minecount
                if (minesInLayout > mineAmount - flagsPlaced) continue;

                //if the frontier tiles are the last tiles on the board, make sure all mines are used
                if (ifLastMines)
                    if (minesInLayout != mineAmount - flagsPlaced) continue;

                //newFlags = flags, copy row by row
                boolean[][] newFlags = new boolean[flags.length][];
                for (int x = 0; x < flags.length; x++) {
                    newFlags[x] = flags[x].clone();
                }

                //place potential mines onto newFlags
                for (int i = 0; i < isMine.length; i++) {
                    if (isMine[i]) {
                        newFlags[frontier[i].x][frontier[i].y] = true;
                    }
                }

                //create activeTileAdjacentFlags to check against nums
                int[] activeTileAdjacentFlags = new int[activeTiles.size()];
                int index = 0;
                for (Pos p : activeTiles) {
                    for (int x = p.x - 1; x <= p.x + 1; x++)
                        for (int y = p.y - 1; y <= p.y + 1; y++) {
                            if (x >= 0 && y >= 0 && x < uncovered.length && y < uncovered[0].length)
                                if (newFlags[x][y]) {
                                    activeTileAdjacentFlags[index]++;
                                }
                        }
                    index++;
                }

                //check activeTileAdjacentFlags against nums, discrepancy means its not a valid layout
                index = 0;
                boolean skip = false;
                for (Pos p : activeTiles) {
                    if (activeTileAdjacentFlags[index] != nums[p.x][p.y]) skip = true;
                    index++;
                }
                if (skip) continue;

                //layout is valid
                {
                    validLayouts++;
                    for (int i = 0; i < frontier.length; i++) {
                        if (isMine[i]) mineTally[i]++;
                    }
                }
            }

            //uncover tiles that are always valid and tiles that are always mines
            for (int i = 0; i < frontier.length; i++) {
                if (mineTally[i] == 0) {
                    tilesUncovered++;
                    uncovered[frontier[i].x][frontier[i].y] = true;
                    changed = true;
                } else if (mineTally[i] == validLayouts) {
                    flagsPlaced++;
                    flags[frontier[i].x][frontier[i].y] = true;
                    changed = true;
                }
            }
            if (printMessages) {
                if (changed) {
                    IO.println("Brute force pass " + bruteForcePass + ": Changed board, running basic rule passes...");
                } else {
                    IO.println("Brute force pass " + bruteForcePass + ": Didn't change board, concluding...");
                }
            }
        }
    }

    //if all flags placed OR all tiles uncovered, board is clear
    if (flagsPlaced == mineAmount
            || tilesUncovered == uncovered.length * uncovered[0].length - mineAmount) {
        if (printMessages) IO.println("Board is solvable without guessing");
        return true;
    } else {
        if (printMessages) IO.println("Board is not solvable without guessing");
        return false;
    }

}

//position record to be used in the solver
record Pos(int x, int y) {}

//get the surround coords
Pos[] surrounding(int x, int y, int width, int height) {
    int amount = 0;
    if (x > 0 && y > 0) amount++;
    if (x > 0) amount++;
    if (x > 0 && y < height - 1) amount++;

    if (y > 0) amount++;
    if (y < height - 1) amount++;

    if (x < width - 1 && y > 0) amount++;
    if (x < width - 1) amount++;
    if (x < width - 1 && y < height - 1) amount++;

    Pos[] surroundings = new Pos[amount];
    int at = 0;

    if (x > 0 && y > 0) {surroundings[at] = new Pos(x - 1, y - 1); at++;}
    if (x > 0) {surroundings[at] = new Pos(x - 1, y); at++;}
    if (x > 0 && y < height - 1) {surroundings[at] = new Pos(x - 1, y + 1); at++;}

    if (y > 0) {surroundings[at] = new Pos(x, y - 1); at++;}
    if (y < height - 1) {surroundings[at] = new Pos(x, y + 1); at++;}

    if (x < width - 1 && y > 0) {surroundings[at] = new Pos(x + 1, y - 1); at++;}
    if (x < width - 1) {surroundings[at] = new Pos(x + 1, y); at++;}
    if (x < width - 1 && y < height - 1) {surroundings[at] = new Pos(x + 1, y + 1); at++;}

    return surroundings;
}

//find the tiles that are adjacent to uncovered tiles but not uncovered (for solver)
Pos[] findFrontier(boolean[][] uncovered, boolean[][] flags) {
    Set<Pos> frontier = new LinkedHashSet<>();
    for (int x = 0; x < uncovered.length; x++)
        for (int y = 0; y < uncovered[0].length; y++) {
            if (uncovered[x][y])
                for (int xx = x - 1; xx <= x + 1; xx++)
                    for (int yy = y - 1; yy <= y + 1; yy++) {
                        if (xx < uncovered.length && xx >= 0)
                            if (yy < uncovered[0].length && yy >= 0)
                                if (!uncovered[xx][yy] && !(xx == x && yy == y) && !flags[xx][yy])
                                      frontier.add(new Pos(xx, yy));
                    }

        }
    return frontier.toArray(new Pos[0]);
}

//print board for solver
void printSolverBoard(int[][] nums, boolean[][] uncovered, boolean[][] mines, boolean[][] flags) {
    int y = 0;
    while (y < mines[0].length) {
        int x = 0;
        while (x < mines.length) {
            if (uncovered[x][y]) {
                //if a tile is both uncovered and flagged, which shouldnt ever happen
                if (flags[x][y]) {
                    IO.print(" UNCOVERED AND FLAGGED ");
                } else {
                    IO.print(nums[x][y]);
                }
            } else {
                if (flags[x][y]) {
                    IO.print("F");
                } else {
                    IO.print("#");
                }
            }
            x++;
        }
        IO.println();
        y++;
    }
}