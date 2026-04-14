package chatbot;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

public class ChatbotGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("AI Chatbot 🤖");
        frame.setSize(420, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Chat Area
        JTextArea chatArea = new JTextArea();
        chatArea.setBounds(20, 20, 360, 380);
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 14));
        chatArea.setBackground(Color.BLACK);
        chatArea.setForeground(new Color(255, 105, 180)); // 🎀 Pink text

        JScrollPane scroll = new JScrollPane(chatArea);
        scroll.setBounds(20, 20, 360, 380);
        frame.add(scroll);

        // Input Field
        JTextField input = new JTextField();
        input.setBounds(20, 420, 250, 35);
        input.setFont(new Font("Arial", Font.PLAIN, 14));
        input.setBackground(Color.DARK_GRAY);
        input.setForeground(new Color(255, 182, 193)); // Light pink input
        frame.add(input);

        // Send Button
        JButton send = new JButton("Send");
        send.setBounds(280, 420, 100, 35);
        send.setBackground(new Color(255, 20, 147)); // Dark pink button
        send.setForeground(Color.WHITE);
        frame.add(send);

        // FAQ Data
        Map<String, String> faq = new HashMap<>();

        faq.put("admission", "Fill application form and attend counseling");
        faq.put("apply", "You can apply online through our website");
        faq.put("courses", "We offer BSc CS, BCA, AI & ML");
        faq.put("fees", "50k to 1 lakh per year");
        faq.put("hostel", "Yes, hostel available for boys and girls");
        faq.put("eligibility", "12th pass with minimum 50%");
        faq.put("placement", "We provide placement assistance");
        faq.put("internship", "Internships available in final year");
        faq.put("duration", "Course duration is 3 years");
        faq.put("location", "College located in Tamil Nadu");
        faq.put("contact", "Call 9876543210");
        faq.put("scholarship", "Scholarships based on merit");
        faq.put("library", "Library with 10,000+ books");
        faq.put("lab", "Modern computer labs available");
        faq.put("transport", "Bus facility available");

        // Action
        ActionListener action = new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String user = input.getText().toLowerCase();
                chatArea.append("🧑 You: " + user + "\n");

                String reply = "🤖 Sorry, I don't understand.";

                for (String key : faq.keySet()) {
                    if (user.contains(key)) {
                        reply = "🤖 " + faq.get(key);
                        break;
                    }
                }

                chatArea.append(reply + "\n\n");
                input.setText("");
            }
        };

        send.addActionListener(action);
        input.addActionListener(action);

        frame.setVisible(true);
    }
}
