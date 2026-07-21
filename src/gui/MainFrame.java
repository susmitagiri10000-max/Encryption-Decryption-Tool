package gui;

import service.TextEncryptionService;
import service.FileEncryptionService;

import javax.swing.*;
import java.awt.*;
import java.io.File;
public class MainFrame extends JFrame {

    // ==========================
    // Text Components
    // ==========================

    private JTextArea inputArea;
    private JTextArea outputArea;

    private JPasswordField passwordField;
    private JButton showPasswordButton;

    private JButton encryptButton;
    private JButton decryptButton;
    private JButton clearButton;

    // ==========================
    // File Components
    // ==========================

    private JButton browseButton;
    private JButton encryptFileButton;
    private JButton decryptFileButton;

    private JLabel fileLabel;

    private File selectedFile;

    // ==========================
    // Status
    // ==========================

    private JLabel statusLabel;

    // ==========================
    // Services
    // ==========================

    private TextEncryptionService textService;
    private FileEncryptionService fileService;

    // ==========================
    // Constructor
    // ==========================

    public MainFrame() {
      textService = new TextEncryptionService();
        fileService = new FileEncryptionService();

        setTitle("Encryption & Decryption Tool");

        setSize(1000, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        createGUI();

        setVisible(true);
    }

    // ==========================
    // GUI
    // ==========================

    private void createGUI() {

        JLabel heading = new JLabel(
                "Encryption & Decryption Tool",
                SwingConstants.CENTER
        );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        add(
                heading,
                BorderLayout.NORTH
        );

        JPanel mainPanel = new JPanel(
                new GridLayout(
                        1,
                        2,
                        15,
                        15
                )
        );

        mainPanel.add(
                createTextEncryptionPanel()
        );

        mainPanel.add(
                createFileEncryptionPanel()
        );

        add(
                mainPanel,
                BorderLayout.CENTER
        );

        statusLabel = new JLabel(
                "Status : Ready"
        );

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(
                        5,
                        10,
                        5,
                        10
                )
        );

        add(
                statusLabel,
                BorderLayout.SOUTH
        );

        // Main Window Background
;
  
    }

    private JPanel createTextEncryptionPanel() {

    JPanel panel = new JPanel(new BorderLayout(10, 10));

    panel.setBorder(
            BorderFactory.createTitledBorder("Text Encryption")
    );

    // ==========================
    // Input Area
    // ==========================

    inputArea = new JTextArea();

    inputArea.setLineWrap(true);

    inputArea.setWrapStyleWord(true);

    JScrollPane inputScroll = new JScrollPane(inputArea);

    inputScroll.setBorder(
            BorderFactory.createTitledBorder("Input Text")
    );

    // ==========================
    // Output Area
    // ==========================

    outputArea = new JTextArea();

    outputArea.setLineWrap(true);

    outputArea.setWrapStyleWord(true);

    outputArea.setEditable(false);

    JScrollPane outputScroll = new JScrollPane(outputArea);

    outputScroll.setBorder(
            BorderFactory.createTitledBorder("Output")
    );

    // ==========================
    // Password Field
    // ==========================

    passwordField = new JPasswordField();
    showPasswordButton = new JButton("Show");

    passwordField.setBorder(
            BorderFactory.createTitledBorder("Password")
    );

    showPasswordButton.addActionListener(e -> {

    if (passwordField.getEchoChar() == 0) {

        // Hide password
        passwordField.setEchoChar('•');
        showPasswordButton.setText("Show");

    } else {

        // Show password
        passwordField.setEchoChar((char) 0);
        showPasswordButton.setText("Hide");

    }

});
    // ==========================
    // Buttons
    // ==========================

    encryptButton = new JButton("Encrypt");

    decryptButton = new JButton("Decrypt");

    clearButton = new JButton("Clear");

    JPanel buttonPanel = new JPanel();

    buttonPanel.add(encryptButton);

    buttonPanel.add(decryptButton);

    buttonPanel.add(clearButton);

    // ==========================
    // Center Panel
    // ==========================

    JPanel centerPanel = new JPanel(
            new GridLayout(2, 1, 10, 10)
    );

    centerPanel.add(inputScroll);

    centerPanel.add(outputScroll);

    JPanel passwordPanel = new JPanel(
        new BorderLayout(5,5)
);

passwordPanel.add(
        passwordField,
        BorderLayout.CENTER
);

passwordPanel.add(
        showPasswordButton,
        BorderLayout.EAST
);


panel.add(
        passwordPanel,
        BorderLayout.NORTH
);

    panel.add(centerPanel, BorderLayout.CENTER);

    panel.add(buttonPanel, BorderLayout.SOUTH);

    // ==========================
    // Encrypt Button
    // ==========================

    encryptButton.addActionListener(e -> {

        try {

         String password =
            new String(passwordField.getPassword());

            String input = inputArea.getText().trim();

            if (input.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter text."
                );

                return;

            }
           
            

            String encrypted =
                    textService.encrypt(input, password);

            outputArea.setText(encrypted);

            statusLabel.setText(
                    "Status : Text Encrypted Successfully"
            );

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Encryption Error",
                    JOptionPane.ERROR_MESSAGE
            );

        }

    });

    // ==========================
    // Decrypt Button
    // ==========================

    decryptButton.addActionListener(e -> {

        try {

            String password =
                    new String(passwordField.getPassword());

            String input = inputArea.getText().trim();

            if (input.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter encrypted text."
                );

                return;

            }

            String decrypted =
                    textService.decrypt(input, password);

            outputArea.setText(decrypted);

            statusLabel.setText(
                    "Status : Text Decrypted Successfully"
            );

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Decryption Error",
                    JOptionPane.ERROR_MESSAGE
            );

        }

    });

    // ==========================
    // Clear Button
    // ==========================

    clearButton.addActionListener(e -> {

        inputArea.setText("");

        outputArea.setText("");

        passwordField.setText("");

        statusLabel.setText("Status : Ready");

    });

    return panel;

}

 private JPanel createFileEncryptionPanel() {

    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    panel.setBorder(
            BorderFactory.createTitledBorder("File Encryption")
    );

    fileLabel = new JLabel("No File Selected");

    browseButton = new JButton("Browse File");
    encryptFileButton = new JButton("Encrypt File");
    decryptFileButton = new JButton("Decrypt File");

    fileLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
    browseButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    encryptFileButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    decryptFileButton.setAlignmentX(Component.CENTER_ALIGNMENT);

    panel.add(Box.createVerticalStrut(20));
    panel.add(fileLabel);

    panel.add(Box.createVerticalStrut(20));
    panel.add(browseButton);

    panel.add(Box.createVerticalStrut(20));
    panel.add(encryptFileButton);

    panel.add(Box.createVerticalStrut(20));
    panel.add(decryptFileButton);

    panel.add(Box.createVerticalGlue());

    // ==========================
    // Browse Button
    // ==========================

    browseButton.addActionListener(e -> {

        JFileChooser chooser = new JFileChooser();

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            selectedFile = chooser.getSelectedFile();

            fileLabel.setText(selectedFile.getName());

            statusLabel.setText("Status : File Selected");

        }

    });

    // ==========================
    // Encrypt File Button
    // ==========================

    encryptFileButton.addActionListener(e -> {

        try {

            if (selectedFile == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select a file first."
                );

                return;

            }

            String password =
                    new String(passwordField.getPassword());

            File outputFolder = new File("encrypted_files");

            if (!outputFolder.exists()) {

                outputFolder.mkdirs();

            }

            File encryptedFile = new File(
                    outputFolder,
                    selectedFile.getName() + ".enc"
            );

            fileService.encryptFile(
                    selectedFile,
                    encryptedFile,
                    password
            );

            JOptionPane.showMessageDialog(
                    this,
                    "File Encrypted Successfully!"
            );

            statusLabel.setText(
                    "Status : File Encrypted"
            );

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Encryption Error",
                    JOptionPane.ERROR_MESSAGE
            );

        }

    });

        // ==========================
    // Decrypt File Button
    // ==========================

    decryptFileButton.addActionListener(e -> {

        try {

            if (selectedFile == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an encrypted file first."
                );

                return;

            }

            String password =
                    new String(passwordField.getPassword());

            File outputFolder = new File("decrypted_files");

            if (!outputFolder.exists()) {

                outputFolder.mkdirs();

            }

            String fileName = selectedFile.getName();

            if (fileName.endsWith(".enc")) {

                fileName = fileName.substring(
                        0,
                        fileName.length() - 4
                );

            }

            File decryptedFile = new File(
                    outputFolder,
                    fileName
            );

            fileService.decryptFile(
                    selectedFile,
                    decryptedFile,
                    password
            );

            JOptionPane.showMessageDialog(
                    this,
                    "File Decrypted Successfully!"
            );

            statusLabel.setText(
                    "Status : File Decrypted"
            );

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Decryption Error",
                    JOptionPane.ERROR_MESSAGE
            );

        }

    });

    return panel;

}
}

