import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeTueMainMenu {

    // Constructor to initialize the main menu
    public TicTacToeTueMainMenu() {
        createMainMenu(); // Call the method to create the main menu
    }

    // Method to create the main menu GUI
    private void createMainMenu() {
        // Create a new JFrame for the main menu
        JFrame mainMenuFrame = new JFrame("Tic Tac Toe Tue: Main Menu");
        mainMenuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainMenuFrame.setLayout(new BorderLayout());  // Use BorderLayout for frame layout

        // Title label with "TUE" in red
        JLabel titleLabel = new JLabel("<html>TIC TAC TOE <font color='red'>TUE</font></html>", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));  // Set font and size for title

        // Create a panel to hold the buttons
        // GridBagLayout allows for flexible layout with easy centering of buttons
        JPanel buttonPanel = new JPanel(new GridBagLayout());
        buttonPanel.setAlignmentX(Component.CENTER_ALIGNMENT);  // Center the panel

        // Define GridBagConstraints to control button positioning and size
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;  // Set position of buttons in the grid
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 5, 5, 5);  // Set padding between buttons

        // Create the first button "VS PLAYER" for multiplayer mode
        JButton playButton = new JButton("PLAY");
        playButton.setFont(new Font("Arial", Font.BOLD, 12));  // Set small font size for the button
        playButton.setPreferredSize(new Dimension(140, 30));  // Set preferred button size
        playButton.addActionListener(e -> {
            mainMenuFrame.dispose();  // Close the main menu window
            new TicTacToeTuePlayers();  // Start the game with Player vs Player mode
        });
        
        // Add the first button to the button panel
        buttonPanel.add(playButton, gbc);

        gbc.gridy = 1; // Move to the next row in the grid

        // Create the second button "VS COMPUTER" for computer player mode
        JButton howToPlayButton = new JButton("HOW TO PLAY");
        howToPlayButton.setFont(new Font("Arial", Font.BOLD, 12));  // Set small font size
        howToPlayButton.setPreferredSize(new Dimension(140, 30));  // Set preferred size for the button
        howToPlayButton.addActionListener(e -> {
            mainMenuFrame.dispose();  // Close the main menu window
            new HowToPlay("./HOW TO PLAY");  // Go to How To Play
        });

        // Add the second button to the button panel
        buttonPanel.add(howToPlayButton, gbc);

        gbc.gridy = 2; // Move to the next row in the grid

        // Create the third button "QUIT GAME" to exit the game
        JButton backButton = new JButton("BACK");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));  // Set small font size for the button
        backButton.setPreferredSize(new Dimension(140, 30));  // Set preferred size
        backButton.addActionListener(e -> {
            mainMenuFrame.dispose();  // Close the main menu window
            new TicTacToeMainMainMenu();  // Go back to main main menu
        });

        // Add the quit button to the button panel
        buttonPanel.add(backButton, gbc);

        // Add the title label and the button panel to the main menu frame
        mainMenuFrame.add(titleLabel, BorderLayout.NORTH);  // Title at the top
        mainMenuFrame.add(buttonPanel, BorderLayout.CENTER);  // Buttons at the center

        // Set the size of the frame based on the title width and button sizes
        mainMenuFrame.setSize(titleLabel.getPreferredSize().width + 50, 300);  // Adjust width to fit the title and buttons
        mainMenuFrame.setLocationRelativeTo(null);  // Center the window on the screen
        mainMenuFrame.setVisible(true);  // Display the frame
    }

    // Main method to run the application
    public static void main(String[] args) {
        new TicTacToeTueMainMenu();  // Run the main menu creation on the Event Dispatch Thread
    }
}