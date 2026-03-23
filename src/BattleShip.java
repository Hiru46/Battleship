import java.util.Scanner;

public class BattleShip {
    // Cell state constants
    static final char EMPTY = '\u0000';
    static final char PLAYER_SHIP = '1';
    static final char COMPUTER_SHIP = '2';
    static final char PLAYER_SUNK = '3';
    static final char COMPUTER_SUNK = '4';
    static final char MISS = '5';
    
    static final int BOARD_SIZE = 10;
    static final int INITIAL_SHIP_COUNT = 5;
    
    static char[][] oceanMap = new char[BOARD_SIZE][BOARD_SIZE];
    static int playerShipCount = INITIAL_SHIP_COUNT;
    static int computerShipCount = INITIAL_SHIP_COUNT;
    static int playerLeftShips = playerShipCount;
    static int computerLeftShips = computerShipCount;
    
    // Scanner shared across the application
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("**** Welcome To Battleships Game ****");
        System.out.println("Right now, the sea is Empty");

        printOceanMap();
        deployPlayerShips();
        printOceanMap();
        deployComputerShips();
        startBattle();
        System.out.println(" ");
        System.out.println("Complete Ocean Map");
        printOceanMap();

        if(computerLeftShips == 0){
            System.out.println(" ");
            System.out.println("Hooray! You Won The Battle");
        }
        else if (playerLeftShips == 0){
            System.out.println(" ");
            System.out.println("You Lost! Computer Won The Battle");
        }
    }

    public static void printOceanMap() {
        // Print legend
        System.out.println("Legend: @ = Your Ship   X = Your Ship Sunk   ! = Computer Ship Sunk   # = Miss   + = Empty");
        // Print column numbers
        System.out.print("   ");
        for (int col = 0; col < BOARD_SIZE; col++) {
            System.out.printf("%2d ", col);
        }
        System.out.println();
        // Print rows
        for (int row = 0; row < BOARD_SIZE; row++) {
            System.out.printf("%2d ", row);
            for (int col = 0; col < BOARD_SIZE; col++) {
                char cell = oceanMap[row][col];
                String symbol;
                if (cell == EMPTY) {
                    symbol = "+";
                } else if (cell == PLAYER_SHIP) {
                    symbol = "@";
                } else if (cell == COMPUTER_SHIP) {
                    symbol = " "; // Hide computer ships
                } else if (cell == PLAYER_SUNK) {
                    symbol = "X";
                } else if (cell == COMPUTER_SUNK) {
                    symbol = "!";
                } else if (cell == MISS) {
                    symbol = "#";
                } else {
                    symbol = String.valueOf(cell);
                }
                System.out.printf(" %s ", symbol);
            }
            System.out.println();
        }
    }

    public static void printRow() {
        System.out.print("  ");
        for (int col = 0; col < oceanMap[0].length; col++) {
            System.out.print(col);
        }
        System.out.println("  ");
    }

    public static void deployPlayerShips() {
        for (int i = 1; i <= playerShipCount; i++) { //Run 5 Times To Take The Inputs
            System.out.print("Enter X coordinate for your ship " + i + ":");
            int row = scanner.nextInt(); //Assign inputs to X co-ordinate
            System.out.print("Enter Y coordinate for your ship " + i + ":");
            int col = scanner.nextInt(); //Assign inputs to Y co-ordinate
            if ((row > (BOARD_SIZE - 1)) || (row < 0) || (col > (BOARD_SIZE - 1)) || (col < 0)) { // Validate user inputs with 0 - 9
                System.out.println("Out of the Map.");
                i--; //Decrement the iterator, taking inputs again correctly
            } else {
                if (oceanMap[row][col] == EMPTY) { //Check whether the entered co-ordinates are free or not
                    System.out.println("Entered location is free.");
                    oceanMap[row][col] = PLAYER_SHIP; //Print the user co-ordinations in the map
                } else {
                    System.out.println("Entered Location is not free.");
                    i--; //Decrement the iterator, taking inputs again correctly
                }
            }
        }

    }

    public static void deployComputerShips() {
        System.out.println("Computer is deploying ships...");
        for (int i = 1; i <= computerShipCount; i++) {
            int row = (int) (Math.random() * BOARD_SIZE); //Generate random numbers within 0-9
            int col = (int) (Math.random() * BOARD_SIZE); //Generate random numbers within 0-9
            System.out.print("Ship " + i + " deployed");
            if ((row > (BOARD_SIZE - 1)) || (row < 0) || (col > (BOARD_SIZE - 1)) || (col < 0)) { // Validate user inputs with 0-9
                System.out.println("Out of Map.");
                i--; //Decrement the iterator, taking inputs again correctly
            } else {
                if (oceanMap[row][col] == EMPTY) { //Check whether the entered co-ordinates are free or not
                    System.out.println(" Location is free. ");
                    oceanMap[row][col] = COMPUTER_SHIP; //Print the computer given co-ordinations in the map
                } else {
                    System.out.println(" Location is not free.");
                    i--; //Decrement the iterator, taking inputs again correctly
                }
            }
        }
    }


    private static boolean isValidCoordinate(int row, int col) {
        return (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE);
    }
    
    private static void handlePlayerAttack(int row, int col) {
        if (oceanMap[row][col] == PLAYER_SHIP) {
            oceanMap[row][col] = PLAYER_SUNK;
            System.out.println("Oh no!, you sunk your own ship.");
            playerLeftShips = playerLeftShips - 1;
        } else if (oceanMap[row][col] == COMPUTER_SHIP) {
            oceanMap[row][col] = COMPUTER_SUNK;
            System.out.println("Boom! You sunk the ship!.");
            computerLeftShips = computerLeftShips - 1;
        } else if (oceanMap[row][col] == EMPTY) {
            oceanMap[row][col] = MISS;
            System.out.println("Sorry, You Missed.");
        } else {
            System.out.println("Already Attacked, Choose Another One.");
            return;
        }
        printShipCounts();
    }
    
    private static void handleComputerAttack(int row, int col) {
        if (oceanMap[row][col] == PLAYER_SHIP) {
            oceanMap[row][col] = PLAYER_SUNK;
            System.out.println("The Computer Sunk One Of Its Own ships.");
            computerLeftShips = computerLeftShips - 1;
        } else if (oceanMap[row][col] == COMPUTER_SHIP) {
            oceanMap[row][col] = COMPUTER_SUNK;
            System.out.println("The Computer Sunk One Of Your Ships!.");
            playerLeftShips = playerLeftShips - 1;
        } else if (oceanMap[row][col] == EMPTY) {
            oceanMap[row][col] = MISS;
            System.out.println("Sorry, Computer Missed.");
        } else {
            System.out.println("Already Attacked, Choose Another One.");
            return;
        }
        printShipCounts();
    }
    
    private static void printShipCounts() {
        System.out.println("Your Ship Count: " + playerLeftShips + " |Computer Ship Count: " + computerLeftShips);
    }

    private static void startBattle() {
        System.out.println(" ");
        System.out.println("The Battle Is Begins , Now It's Your Turn");
        while ((computerLeftShips > 0) && (playerLeftShips > 0)) {
            // Player's turn
            System.out.println("Enter X Coordinates To Your Target :=");
            int targetRow = scanner.nextInt();
            System.out.println("Enter Y Coordinates To Your Target :=");
            int targetCol = scanner.nextInt();
            
            if (!isValidCoordinate(targetRow, targetCol)) {
                System.out.println("Out of the Map.");
                continue;
            }
            
            handlePlayerAttack(targetRow, targetCol);
            
            if ((computerLeftShips <= 0) || (playerLeftShips <= 0)) {
                break;
            }
            
            System.out.println(" ");
            System.out.println("Computer's Turn");
            int computerRow = (int) (Math.random() * BOARD_SIZE);
            int computerCol = (int) (Math.random() * BOARD_SIZE);
            
            if (!isValidCoordinate(computerRow, computerCol)) {
                System.out.println("Out of the Map.");
                continue;
            }
            
            handleComputerAttack(computerRow, computerCol);
            
            System.out.println(" ");
            printOceanMap();
        }
    }
}