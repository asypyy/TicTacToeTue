import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeMainMainMenu {

    // Constructor to initialize the main menu
    public TicTacToeMainMainMenu() {
        createMainMainMenu(); // Call the method to create the main menu
    }

    // Method to create the main menu GUI
    private void createMainMainMenu() {
        // Create a new JFrame for the main menu
        JFrame mainMenuFrame = new JFrame("Tic Tac Toe: Main Main Menu");
        mainMenuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainMenuFrame.setLayout(new BorderLayout());  // Use BorderLayout for frame layout

        // Title label without "TUE"
        JLabel titleLabel = new JLabel("TIC TAC TOE", SwingConstants.CENTER);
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

        // Create the first button "PLAY" for tic tac toe menu
        JButton play = new JButton("PLAY");
        play.setFont(new Font("Arial", Font.BOLD, 12));  // Set small font size for the button
        play.setPreferredSize(new Dimension(140, 30));  // Set preferred button size
        play.addActionListener(e -> {
            mainMenuFrame.dispose();  // Close the main menu window
            new TicTacToeMainMenu();  // Go to tic tac toe menu
        });
        
        // Add the first button to the button panel
        buttonPanel.add(play, gbc);

        gbc.gridy = 1; // Move to the next row in the grid

        // Create the second button "VS COMPUTER" for computer player mode
        JButton unknown = new JButton("???");
        unknown.setFont(new Font("Arial", Font.BOLD, 12));  // Set small font size
        unknown.setPreferredSize(new Dimension(140, 30));  // Set preferred size for the button
        unknown.addActionListener(e -> {
            mainMenuFrame.dispose();  // Close the main menu window
            new TicTacToeTueMainMenu();  // Go to tic tac toe tue menu
        });

        // Add the second button to the button panel
        buttonPanel.add(unknown, gbc);

        gbc.gridy = 2; // Move to the next row in the grid

        // Create the third button "QUIT GAME" to exit the game
        JButton quitButton = new JButton("QUIT GAME");
        quitButton.setFont(new Font("Arial", Font.BOLD, 12));  // Set small font size for the button
        quitButton.setPreferredSize(new Dimension(140, 30));  // Set preferred size
        quitButton.addActionListener(e -> System.exit(0));  // Close the application when clicked

        // Add the quit button to the button panel
        buttonPanel.add(quitButton, gbc);

        // Add the title label and the button panel to the main menu frame
        mainMenuFrame.add(titleLabel, BorderLayout.NORTH);  // Title at the top
        mainMenuFrame.add(buttonPanel, BorderLayout.CENTER);  // Buttons at the center

        // Set the size of the frame based on the title width and button sizes
        mainMenuFrame.setSize(395, 300);  // Adjust width to 395 and height to 300
        mainMenuFrame.setLocationRelativeTo(null);  // Center the window on the screen
        mainMenuFrame.setVisible(true);  // Display the frame
    }

    // Main method to run the application
    public static void main(String[] args) {
        new TicTacToeMainMainMenu();  // Run the main menu
    }
}
