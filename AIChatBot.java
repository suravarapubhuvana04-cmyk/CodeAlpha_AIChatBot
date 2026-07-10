import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class AIChatBot extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    public AIChatBot() {

        setTitle("AI ChatBot");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();

        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(this);
        inputField.addActionListener(this);

        chatArea.append("Bot : Hello! I'm your AI ChatBot.\n");
        chatArea.append("Bot : Ask me anything.\n\n");

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String userMessage = inputField.getText().trim();

        if(userMessage.isEmpty())
            return;

        chatArea.append("You : " + userMessage + "\n");

        String reply = getResponse(userMessage);

        chatArea.append("Bot : " + reply + "\n\n");

        inputField.setText("");
    }

    private String getResponse(String message) {

        message = message.toLowerCase();

        if(message.contains("hello") || message.contains("hi"))
            return "Hello! Nice to meet you.";

        else if(message.contains("how are you"))
            return "I'm doing great! Thanks for asking.";

        else if(message.contains("your name"))
            return "I'm CodeAlpha AI ChatBot.";

        else if(message.contains("java"))
            return "Java is a powerful object-oriented programming language.";

        else if(message.contains("oop"))
            return "OOP stands for Object-Oriented Programming.";

        else if(message.contains("ai"))
            return "Artificial Intelligence enables machines to simulate human intelligence.";

        else if(message.contains("machine learning"))
            return "Machine Learning is a branch of AI that learns from data.";

        else if(message.contains("nlp"))
            return "NLP stands for Natural Language Processing.";

        else if(message.contains("bye"))
            return "Goodbye! Have a great day.";

        else if(message.contains("thank"))
            return "You're welcome!";

        else
            return "Sorry, I don't understand. Please ask another question.";
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new AIChatBot());

    }
}
