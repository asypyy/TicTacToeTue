import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class TicTacToeComputer {

    private static final int SIZE = 3; // Grid size
    private JFrame frame; // Main frame
    private JButton[][] buttons = new JButton[SIZE][SIZE]; // 3x3 buttons for the grid
    private char[][] board = new char[SIZE][SIZE]; // Logical board for tracking moves
    private char currentPlayer; // Current player ('X' or 'O')
    private char playerSymbol; // Symbol for the player ('X' or 'O')
    private char computerSymbol; // Symbol for the computer
    private JLabel turnLabel; // Label to display the current player's turn
    private Random random = new Random(); // Random object for computer moves

    public TicTacToeComputer() {
        initializeBoard(); // Initialize the game board
        chooseFirstPlayer(); // Let the player choose who moves first
        createGUI(); // Create the graphical interface
    }

    private void initializeBoard() {
        // Initialize the logical board to empty (' ')
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    private void chooseFirstPlayer() {
        // Show a dialog to let the player choose to play first or let the computer play first
        int choice = JOptionPane.showOptionDialog(null,
                "Please choose your symbol? (X moves first)", "Choose Turn",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE,
                null, new Object[]{"X", "O"}, "Yes, I go first");

        if (choice == 0) { //if player choose to play first
            playerSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = playerSymbol;
        } else { //if player choose for computer to play first
            playerSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = computerSymbol;
        }
    }

    private void createGUI() {
        frame = new JFrame("Tic Tac Toe Tue: VS COMPUTER (2D GAME MODE)");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top panel with turn label
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        // Create and set up the turn label at the top
        turnLabel = new JLabel("Player " + currentPlayer + "'s Turn");
        turnLabel.setFont(new Font("Arial", Font.BOLD, 20));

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

        // Main panel with 3x3 grid of buttons
        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE));
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                JButton button = new JButton(" ");
                button.setFont(new Font("Arial", Font.BOLD, 40));
                button.setFocusPainted(false); // Remove focus border
                button.addActionListener(new ButtonClickListener(i, j)); // Add listener
                buttons[i][j] = button;
                gridPanel.add(button);
            }
        }

        // Add components to the frame
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(gridPanel, BorderLayout.CENTER);
        frame.setSize(400, 400);
        frame.setLocationRelativeTo(null); // Center the frame
        frame.setVisible(true);

        // If computer goes first, make the first move
        if (currentPlayer == computerSymbol) {
            computerMove();
        }
    }

    private boolean checkWinner(char player) {
        // Check rows and columns
        for (int i = 0; i < SIZE; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) || // Row
            (board[0][i] == player && board[1][i] == player && board[2][i] == player)) { // Column
                return true;
            }
        }
        // Check diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) || // Main diagonal
        (board[0][2] == player && board[1][1] == player && board[2][0] == player)) { // Anti-diagonal
            return true;
        }
        return false;
    }

    private boolean isBoardFull() {
        // Check if all cells are filled
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    private void computerMove() {
        // Randomly select an empty cell for the computer's move
        int row, col;
        do {
            row = random.nextInt(SIZE);
            col = random.nextInt(SIZE);
        } while (board[row][col] != ' ');

        // Make the move
        board[row][col] = computerSymbol;
        buttons[row][col].setText(String.valueOf(computerSymbol));
        buttons[row][col].setEnabled(false);

        // Check for a winner or a tie
        if (checkWinner(computerSymbol)) {
            endGame("Computer (" + computerSymbol + ") wins!");
        } else if (isBoardFull()) {
            endGame("It's a tie!");
        } else {
            currentPlayer = playerSymbol;
            turnLabel.setText("Player " + playerSymbol + "'s Turn");
        }
    }

    private void endGame(String message) {
        // Show the game result in a dialog
        int choice = JOptionPane.showOptionDialog(frame, message, "Game Over",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, new Object[]{"Main Menu", "New Game"}, "Play Again");

        if (choice == 0) {
            goToMainMenu(); // Go to main menu
        } else if (choice == 1){
            startNewGame(); // Restart the game
        }
    }

    private class ButtonClickListener implements ActionListener {
        private int row, col;

        public ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            // Make a move if the cell is empty
            if (board[row][col] == ' ' && currentPlayer == playerSymbol) {
                board[row][col] = playerSymbol;
                buttons[row][col].setText(String.valueOf(playerSymbol));
                buttons[row][col].setEnabled(false);

                // Check for a winner or a tie
                if (checkWinner(playerSymbol)) {
                    endGame("Player " + playerSymbol + " wins!");
                } else if (isBoardFull()) {
                    endGame("It's a tie!");
                } else {
                    currentPlayer = computerSymbol;
                    turnLabel.setText("Computer " + computerSymbol + "'s Turn");
                    Timer delayTimer = new Timer(500, actionEvent -> {
                    computerMove(); // Empty line
                    });
                    delayTimer.setRepeats(false); // Ensure the timer only runs once
                    delayTimer.start();
        }
                }
        }
    }
    
    private void startNewGame() {
        new TicTacToeComputer(); // Create a new game instance
        frame.dispose(); // Close the current game window
    }
    
    private void goToMainMenu() {
        frame.dispose(); // Close the current game window
        new TicTacToeMainMenu(); //Open Main Menu
    }

    public static void main(String[] args) {
        new TicTacToeComputer(); // Start the game
    }
}
