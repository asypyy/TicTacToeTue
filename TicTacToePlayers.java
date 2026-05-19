import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToePlayers {
    private static final int SIZE = 3; // Grid size
    private JFrame frame; // Main frame
    private JButton[][] buttons = new JButton[SIZE][SIZE]; // 3x3 buttons for the grid
    private char[][] board = new char[SIZE][SIZE]; // Logical board for tracking moves
    private char currentPlayer = 'X'; // Current player ('X' or 'O')
    private JLabel turnLabel; // Label to display the current player's turn

    public TicTacToePlayers() {
        initializeBoard(); // Initialize the game board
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

    private void createGUI() {
        frame = new JFrame("Tic Tac Toe: Player VS Player");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Create a panel for the top section (buttons and turn label)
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
            if (board[row][col] == ' ') {
                board[row][col] = currentPlayer;
                buttons[row][col].setText(String.valueOf(currentPlayer));
                buttons[row][col].setEnabled(false); // Disable the button

                // Check for a winner or a tie
                if (checkWinner(currentPlayer)) {
                    endGame("Player " + currentPlayer + " wins!");
                } else if (isBoardFull()) {
                    endGame("It's a tie!");
                } else {
                    // Switch player turn
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                    turnLabel.setText("Player " + currentPlayer + "'s Turn");
                }
            }
        }
    }
    
    private void startNewGame() {
        new TicTacToePlayers(); // Create a new game instance
        frame.dispose(); // Close the current game window
    }
    
    private void goToMainMenu() {
        frame.dispose(); // Close the current game window
        new TicTacToeMainMenu(); //Open Main Menu
    }
    
    public static void main(String[] args) {
        new TicTacToePlayers(); // Start the game
    }
}
