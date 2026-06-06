import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatBotGUI extends JFrame implements ActionListener {

    JTextArea chatArea;
    JTextField userInput;
    JButton sendButton;

    public ChatBotGUI() {
        setTitle("AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        userInput = new JTextField();
        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(userInput, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(this);

        setVisible(true);

        chatArea.append("Bot: Hello! Ask me anything.\n");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String message = userInput.getText().toLowerCase();

        chatArea.append("You: " + message + "\n");

        String response;

        if(message.contains("hello") || message.contains("hi")) {
            response = "Hello! How can I help you?";
        }
        else if(message.contains("name")) {
            response = "I am CodeAlpha AI ChatBot.";
        }
        else if(message.contains("java")) {
            response = "Java is a popular object-oriented programming language.";
        }
        else if(message.contains("bye")) {
            response = "Goodbye! Have a great day.";
        }
        else {
            response = "Sorry, I don't understand that question.";
        }

        chatArea.append("Bot: " + response + "\n\n");
        userInput.setText("");
    }

    public static void main(String[] args) {
        new ChatBotGUI();
    }
}
