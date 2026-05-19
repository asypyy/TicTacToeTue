import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HowToPlay {

    private JFrame frame;                // Main frame
    private JLabel imageLabel;          // Label to display images
    private JButton prevButton, nextButton;  // Navigation buttons
    private List<ImageIcon> images;     // List of images
    private int currentIndex = 0;       // Current image index
    private final int IMAGE_WIDTH = 734;  // Fixed image width
    private final int IMAGE_HEIGHT = 700; // Fixed image height

    public HowToPlay(String folderPath) {
        loadImages(folderPath);  // Load images from the folder
        createGUI();             // Create the GUI
    }

    private void loadImages(String folderPath) {
        images = new ArrayList<>();
        File folder = new File(folderPath);
        if (folder.exists() && folder.isDirectory()) {
            File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));

            if (files != null) {
                // Sort files numerically based on the numeric value in their names
                Arrays.sort(files, (f1, f2) -> {
                    String name1 = f1.getName().replaceAll("\\D", ""); // Extract numeric part
                    String name2 = f2.getName().replaceAll("\\D", ""); // Extract numeric part
                    return Integer.compare(Integer.parseInt(name1), Integer.parseInt(name2));
                });

                for (File file : files) {
                    // Scale each image to fit 734x700
                    ImageIcon originalIcon = new ImageIcon(file.getAbsolutePath());
                    Image scaledImage = originalIcon.getImage().getScaledInstance(IMAGE_WIDTH, IMAGE_HEIGHT, Image.SCALE_SMOOTH);
                    images.add(new ImageIcon(scaledImage)); // Add scaled image to list
                }
            }
        }
        if (images.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No PNG images found in the folder!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void createGUI() {
        frame = new JFrame("How to Play");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Header panel with "Back" button
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> goToMainMenu()); // Close the frame when clicked
        headerPanel.add(backButton);

        // Image display panel
        imageLabel = new JLabel("", SwingConstants.CENTER);
        if (!images.isEmpty()) {
            imageLabel.setIcon(images.get(currentIndex));
        } else {
            imageLabel.setText("No images to display");
        }

        // Navigation panel
        JPanel navPanel = new JPanel(new BorderLayout());
        prevButton = new JButton("Previous");
        nextButton = new JButton("Next");

        // Set the same size for both buttons
        Dimension buttonSize = new Dimension(120, 40);
        prevButton.setPreferredSize(buttonSize);
        nextButton.setPreferredSize(buttonSize);

        prevButton.addActionListener(e -> showPreviousImage());
        nextButton.addActionListener(e -> showNextImage());

        prevButton.setEnabled(false); // Disable "Previous" at the start
        if (images.size() <= 1) {
            nextButton.setEnabled(false); // Disable "Next" if there's only one image
        }

        // Add buttons to the navigation panel
        navPanel.add(prevButton, BorderLayout.WEST);
        navPanel.add(nextButton, BorderLayout.EAST);

        // Add panels to the frame
        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(imageLabel, BorderLayout.CENTER);
        frame.add(navPanel, BorderLayout.SOUTH);

        // Set frame size to fit the fixed image dimensions
        frame.setSize(IMAGE_WIDTH + 10, IMAGE_HEIGHT + 100); // Adjust for header and buttons
        frame.setLocationRelativeTo(null); // Center on screen
        frame.setVisible(true); // Make visible
    }

    private void showPreviousImage() {
        if (currentIndex > 0) {
            currentIndex--;
            updateImage();
        }
    }

    private void showNextImage() {
        if (currentIndex < images.size() - 1) {
            currentIndex++;
            updateImage();
        }
    }

    private void updateImage() {
        imageLabel.setIcon(images.get(currentIndex)); // Update the image
        prevButton.setEnabled(currentIndex > 0); // Enable/disable "Previous" button
        nextButton.setEnabled(currentIndex < images.size() - 1); // Enable/disable "Next" button
    }

    private void goToMainMenu() {
        frame.dispose(); // Close the current game window
        new TicTacToeTueMainMenu(); //Open Main Menu
    }

    public static void main(String[] args) {
        new HowToPlay("./HOW TO PLAY");
    }
}
