
import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton clearButton;

    private Chatbot chatbot;

    public Main() {

        chatbot = new Chatbot();

        setTitle("Nova AI Chatbot");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 245, 250));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Heading
        JLabel heading = new JLabel(
                "Nova AI Chatbot", SwingConstants.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(35, 75, 130));

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setBackground(Color.WHITE);
        chatArea.setMargin(new Insets(12, 12, 12, 12));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        // Buttons
        sendButton = new JButton("Send");
        clearButton = new JButton("Clear Chat");

        sendButton.setBackground(new Color(35, 120, 210));
        sendButton.setForeground(Color.WHITE);
        sendButton.setFocusPainted(false);

        clearButton.setBackground(new Color(220, 80, 80));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);

        // Bottom panel
        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.add(inputField, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 8, 0));
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);

        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        // Add components
        mainPanel.add(heading, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button actions
        sendButton.addActionListener(e -> sendMessage());

        inputField.addActionListener(e -> sendMessage());

        clearButton.addActionListener(e -> clearChat());

        // Welcome message
        chatArea.append(
                "Nova: Hello! Welcome to Nova AI Chatbot.\n");
        chatArea.append(
                "Nova: Type 'help' to see what I can answer.\n\n");

        setVisible(true);
    }

    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = chatbot.getResponse(message);

        chatArea.append("Nova: " + response + "\n\n");

        inputField.setText("");

        chatArea.setCaretPosition(
                chatArea.getDocument().getLength());
    }

    private void clearChat() {

        chatArea.setText("");

        chatArea.append(
                "Nova: Chat cleared! How can I help you?\n\n");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Main();
        });
    }
}
