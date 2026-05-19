import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class TicTacToeTueComputer {

    private static final int SIZE = 3; // Size of the Tic Tac Toe grid (3x3)
    private JFrame frame; // Main frame of the application
    private JPanel mainPanel; // Panel to hold the grid of the game
    private JPanel[][] subPanels = new JPanel[SIZE][SIZE]; // Sub-panels for each section of the main grid
    private JButton[][][] boardButtons = new JButton[SIZE][SIZE][SIZE * SIZE]; // Buttons for each cell in the grid
    private char[][][] board = new char[SIZE][SIZE][SIZE * SIZE]; // Represents the game state of each sub-grid
    private char[][] metaBoard = new char[SIZE][SIZE]; // Board that tracks which player won each sub-grid
    private char[] players = {'X', 'O'}; // Players (X and O)
    private int currentPlayer = 0; // Keeps track of the current player (0: X, 1: O)
    private int nextBoardRow = -1, nextBoardCol = -1; // Tracks where the next move should be made (in the meta-board)
    private int lastViewedRow = -1, lastViewedCol = -1; // Tracks the last viewed sub-grid
    private int[] playerSubgridCount = {0, 0}; // Tracks the number of sub-grids claimed by each player
    private JLabel turnLabel; // Label to display the current player's turn
    private Random random = new Random(); // For computer moves

    public TicTacToeTueComputer() {
        initializeBoard(); // Initialize the board state
        createGUI(); // Set up the graphical user interface
    }

    private void initializeBoard() {
        // Initialize the metaBoard and board arrays to empty states
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                metaBoard[i][j] = ' ';
                for (int k = 0; k < SIZE * SIZE; k++) {
                    board[i][j][k] = ' ';
                }
            }
        }
    }

    private void createGUI() {
        frame = new JFrame("Tic Tac Toe Tue: VS Computer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Create a panel for the top section (buttons and turn label)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); 

        // Create and set up the turn label at the top
        turnLabel = new JLabel(players[currentPlayer] + "'s Turn", SwingConstants.CENTER);
        turnLabel.setFont(new Font("Arial", Font.BOLD, 30)); // Increased font size for readability
        turnLabel.setForeground(Color.BLACK);

        // "Main Menu" button to the left of the turn label
        JButton mainMenuButton = new JButton("Main Menu");
        mainMenuButton.addActionListener(e -> goToMainMenu()); // Action to go to the main menu

        // "New Game" button to the right of the turn label
        JButton newGameButton = new JButton("New Game");
        newGameButton.addActionListener(e -> startNewGame()); // Action to start a new game

        // Add the buttons and turn label to the top panel
        topPanel.add(mainMenuButton);
        topPanel.add(turnLabel);
        topPanel.add(newGameButton);

        // Main panel for the Tic Tac Toe grid (sub-grids)
        mainPanel = new JPanel(new GridLayout(SIZE, SIZE));
        for (int rowBlock = 0; rowBlock < SIZE; rowBlock++) {
            for (int colBlock = 0; colBlock < SIZE; colBlock++) {
                // Create each sub-grid panel
                JPanel subPanel = new JPanel(new GridLayout(SIZE, SIZE));
                subPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
                subPanels[rowBlock][colBlock] = subPanel;

                // Add buttons to each sub-panel
                for (int cell = 0; cell < SIZE * SIZE; cell++) {
                    int subRow = cell / SIZE;
                    int subCol = cell % SIZE;
                    JButton button = new JButton(" ");
                    boardButtons[rowBlock][colBlock][cell] = button;
                    button.setFont(new Font("Arial", Font.BOLD, 20));
                    button.addActionListener(new ButtonClickListener(rowBlock, colBlock, subRow, subCol)); // Action listener for button clicks
                    subPanel.add(button);
                }
                mainPanel.add(subPanel);
            }
        }

        // Bottom panel for additional controls (back to selected grid, zoom out)
        JPanel buttonPanelBottom = new JPanel(new GridLayout(2, 1));

        // Back to selected grid button
        JButton backToSelectedGridButton = new JButton("Back to Selected Grid");
        backToSelectedGridButton.addActionListener(e -> {
            if (lastViewedRow != -1 && lastViewedCol != -1) {
                zoomToSubGrid(lastViewedRow, lastViewedCol);
            } else {
                JOptionPane.showMessageDialog(frame, "No grid has been selected yet.");
            }
        });

        // Zoom out to view the full grid button
        JButton zoomOutButton = new JButton("View Full Grid");
        zoomOutButton.addActionListener(e -> viewFullGrid());

        buttonPanelBottom.add(backToSelectedGridButton);
        buttonPanelBottom.add(zoomOutButton);

        // Add the panels to the frame
        frame.add(topPanel, BorderLayout.NORTH); 
        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(buttonPanelBottom, BorderLayout.SOUTH);
        frame.pack(); // Adjust the frame size based on its content
        frame.setSize(600, 600); // Set the frame size manually
        frame.setLocationRelativeTo(null); // Center the frame on the screen
        frame.setVisible(true); // Make the frame visible
    }

    private void viewFullGrid() {
        // Make all sub-grids visible
        for (int rowBlock = 0; rowBlock < SIZE; rowBlock++) {
            for (int colBlock = 0; colBlock < SIZE; colBlock++) {
                subPanels[rowBlock][colBlock].setVisible(true);
            }
        }
        mainPanel.setLayout(new GridLayout(SIZE, SIZE)); // Set the main panel layout
        frame.revalidate();
        frame.repaint();
    }

    private void zoomToSubGrid(int row, int col) {
        // Check if the sub-grid is full or already won, if so show full grid
        if (metaBoard[row][col] != ' ' || isFull(getSubgrid(row, col))) {
            JOptionPane.showMessageDialog(frame, "The selected subgrid is already won or full. Please choose another one.");
            nextBoardRow = -1;
            nextBoardCol = -1;
            lastViewedRow = -1;
            lastViewedCol = -1;
            viewFullGrid();
            return;
        }

        // Hide all sub-grids and only show the selected one
        for (int rowBlock = 0; rowBlock < SIZE; rowBlock++) {
            for (int colBlock = 0; colBlock < SIZE; colBlock++) {
                subPanels[rowBlock][colBlock].setVisible(rowBlock == row && colBlock == col);
            }
        }
        mainPanel.setLayout(new GridLayout(SIZE, SIZE));
        frame.revalidate();
        frame.repaint();

        // Update last viewed sub-grid
        lastViewedRow = row;
        lastViewedCol = col;
    }

    private char[][] getSubgrid(int row, int col) {
        // Extract the subgrid (a 3x3 section of the board)
        char[][] subgrid = new char[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(board[row][col], i * SIZE, subgrid[i], 0, SIZE);
        }
        return subgrid;
    }

    private boolean isFull(char[][] board) {
        // Check if the board is full (no empty spaces)
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == ' ') return false; // Found an empty cell
            }
        }
        return true; // All cells are filled
    }

    private boolean checkWinner(char[][] board, char player) {
        // Check if the player has won the board (either row, column, or diagonal)
        for (int i = 0; i < SIZE; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) 
                return true; // Check rows
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) 
                return true; // Check columns
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) 
            return true; // Check main diagonal
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) 
            return true; // Check anti-diagonal
        return false; // No winner
    }

    private void overlaySubGrid(int rowBlock, int colBlock, char player) {
        // Overlay the winning player's symbol on the sub-grid
        JPanel subPanel = subPanels[rowBlock][colBlock];
        subPanel.removeAll();

        JLabel overlayLabel = new JLabel(String.valueOf(player), SwingConstants.CENTER);
        overlayLabel.setFont(new Font("Arial", Font.BOLD, 100));
        overlayLabel.setForeground(Color.RED);

        subPanel.setLayout(new BorderLayout());
        subPanel.add(overlayLabel, BorderLayout.CENTER); // Add the label to the center

        subPanel.revalidate(); // Refresh the sub-panel
        subPanel.repaint();
    }

    private void showWinDialog(char player) {
        String message = "Player " + player + " wins the game! Congratulations!";
        Object[] options = {"Main Menu", "New Game"};
        
        int choice = JOptionPane.showOptionDialog(frame, message, "Game Over", 
                                                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, 
                                                null, options, options[0]);
        
        if (choice == 0) {
            // Go to Main Menu
            goToMainMenu();
        } else if (choice == 1) {
            // Start a New Game
            startNewGame();
        }
    }

    private void startTiebreaker() {
        // Display the full grid before announcing the winner
        viewFullGrid();

        // Compare the subgrid counts to determine the winner
        if (playerSubgridCount[0] > playerSubgridCount[1]) {
            String message = "Player X wins the tiebreaker!";
            Object[] options = {"Main Menu", "New Game"};
        
            int choice = JOptionPane.showOptionDialog(frame, message, "Game Over", 
                                                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, 
                                                    null, options, options[0]);
            
            if (choice == 0) {
                // Go to Main Menu
                goToMainMenu();
            } else if (choice == 1) {
                // Start a New Game
                startNewGame();
            }
        }
        else if (playerSubgridCount[1] > playerSubgridCount[0]) {
            String message = "Player O wins the tiebreaker!";
            Object[] options = {"Main Menu", "New Game"};
        
            int choice = JOptionPane.showOptionDialog(frame, message, "Game Over", 
                                                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, 
                                                    null, options, options[0]);
            
            if (choice == 0) {
                // Go to Main Menu
                goToMainMenu();
            } else if (choice == 1) {
                // Start a New Game
                startNewGame();
            }
        }
        else {
            String message = "The game is a tie! No player claimed more subgrids.";
            Object[] options = {"Main Menu", "New Game"};
        
            int choice = JOptionPane.showOptionDialog(frame, message, "Game Over", 
                                                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, 
                                                    null, options, options[0]);
            
            if (choice == 0) {
                // Go to Main Menu
                goToMainMenu();
            } else if (choice == 1) {
                // Start a New Game
                startNewGame();
            }
        }
        frame.dispose();
    }
    
    private void makeComputerMove() {
        // If nextBoardRow and nextBoardCol are still -1, choose a random sub-grid to start
        if (nextBoardRow == -1 || nextBoardCol == -1) {
            nextBoardRow = random.nextInt(SIZE);
            nextBoardCol = random.nextInt(SIZE);
        }

        // Try to find the next valid move in the given sub-grid
        for (int i = 0; i < SIZE * SIZE; i++) {
            int cellRow = i / SIZE;
            int cellCol = i % SIZE;

            // Check if the cell is empty and if the meta-board allows playing there
            if (board[nextBoardRow][nextBoardCol][i] == ' ' && metaBoard[nextBoardRow][nextBoardCol] == ' ') {
                // Make the computer's move
                board[nextBoardRow][nextBoardCol][i] = players[currentPlayer];
                boardButtons[nextBoardRow][nextBoardCol][i].setText(String.valueOf(players[currentPlayer]));

                char[][] subBoard = getSubgrid(nextBoardRow, nextBoardCol);
                // Check if the computer wins the sub-board
                if (checkWinner(subBoard, players[currentPlayer])) {
                    metaBoard[nextBoardRow][nextBoardCol] = players[currentPlayer];
                    overlaySubGrid(nextBoardRow, nextBoardCol, players[currentPlayer]);
                    JOptionPane.showMessageDialog(frame, "Computer wins this subgrid!");
                    playerSubgridCount[currentPlayer]++;
                } else if (isFull(subBoard)) {
                    metaBoard[nextBoardRow][nextBoardCol] = '-';
                }

                // Check if the computer wins the entire game
                if (checkWinner(metaBoard, players[currentPlayer])) {
                    viewFullGrid();
                    showWinDialog(players[currentPlayer]);
                    frame.dispose();
                    return;
                }

                // If the meta-board is full, start tiebreaker
                if (isFull(metaBoard)) {
                    startTiebreaker();
                    return;
                }

                // Set the next valid sub-grid based on the move made
                nextBoardRow = cellRow;
                nextBoardCol = cellCol;
                currentPlayer = 1 - currentPlayer;
                turnLabel.setText(players[currentPlayer] + "'s Turn");

                // Trigger the next computer move with a delay
                if (currentPlayer == 1) {
                    Timer delayTimer = new Timer(500, e -> makeComputerMove());
                    delayTimer.setRepeats(false);
                    delayTimer.start();
                }
                return;
            }
        }

        // If no valid move is found in the current sub-grid, search for the next available sub-grid
        nextBoardRow = -1;
        nextBoardCol = -1;
        makeComputerMove();  // Recursive call to try again
    }

    private class ButtonClickListener implements ActionListener {
        private int boardRow, boardCol, cellRow, cellCol;

        public ButtonClickListener(int boardRow, int boardCol, int cellRow, int cellCol) {
            this.boardRow = boardRow;
            this.boardCol = boardCol;
            this.cellRow = cellRow;
            this.cellCol = cellCol;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            
            // Ensure the move is valid before proceeding
            if ((nextBoardRow != -1 && nextBoardCol != -1 && (boardRow != nextBoardRow || boardCol != nextBoardCol)) ||
                metaBoard[boardRow][boardCol] != ' ' ||
                board[boardRow][boardCol][cellRow * SIZE + cellCol] != ' ') {
                JOptionPane.showMessageDialog(frame, "Invalid move! Try again.");
                return;
            }
        
            // Make the move for the current player
            board[boardRow][boardCol][cellRow * SIZE + cellCol] = players[currentPlayer];
            boardButtons[boardRow][boardCol][cellRow * SIZE + cellCol].setText(String.valueOf(players[currentPlayer]));
        
            // Check if the player wins the sub-grid
            char[][] subBoard = getSubgrid(boardRow, boardCol);
            if (checkWinner(subBoard, players[currentPlayer])) {
                metaBoard[boardRow][boardCol] = players[currentPlayer]; // Mark the sub-grid as won
                JOptionPane.showMessageDialog(frame, "Player " + players[currentPlayer] + " wins this subgrid!");
                overlaySubGrid(boardRow, boardCol, players[currentPlayer]);
                playerSubgridCount[currentPlayer]++; // Increment the subgrid claim count for the current player
            } else if (isFull(subBoard)) {
                metaBoard[boardRow][boardCol] = '-'; // Mark sub-grid as full but no winner
            }
        
            // Check if the player wins the overall game
            if (checkWinner(metaBoard, players[currentPlayer])) {
                viewFullGrid(); // Show the full grid view
                showWinDialog(players[currentPlayer]); // Show the win dialog
                frame.dispose();
                return;
            }
        
            // If the meta-board is full, start the tiebreaker
            if (isFull(metaBoard)) {
                startTiebreaker();
                return;
            }
        
            // Prepare for the next player's turn
            nextBoardRow = cellRow;
            nextBoardCol = cellCol;
            currentPlayer = 1 - currentPlayer;
        
            // Update the turn label
            turnLabel.setText(players[currentPlayer] + "'s Turn");
            
            if (currentPlayer == 1) { // If computer's turn, computer makes move
                    Timer delayTimer = new Timer(500, event -> makeComputerMove());
                    delayTimer.setRepeats(false);
                    delayTimer.start();
                }
        
            // Delay before zooming into the next sub-grid
            Timer delayTimer = new Timer(500, actionEvent -> {
                zoomToSubGrid(nextBoardRow, nextBoardCol); // Zoom into the next grid after the delay
            });
            delayTimer.setRepeats(false); // Ensure the timer only runs once
            delayTimer.start();
        }
    }

    private void goToMainMenu() {
        frame.dispose(); // Close the current game window
        //new TicTacToeTueMainMenu(); //Open Main Menu
    }

    private void startNewGame() {
        new TicTacToeTueComputer(); // Create a new game instance
        frame.dispose(); // Close the current game window
    }

    public static void main(String[] args) {
        new TicTacToeTueComputer(); // Start the game
    }
}