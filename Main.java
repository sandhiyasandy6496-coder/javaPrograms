import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

   class ValentineGreetingCard {

    public static void main(String[] args) {

        JFrame frame = new JFrame("💖 Valentine Greeting Card 💖");
        frame.setSize(450, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(Color.PINK);
        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel("💘 Happy Valentine's Day 💘", JLabel.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setForeground(Color.RED);

        JTextArea message = new JTextArea(
                "Dear Valentine,\n\n" +
                "May your day be filled with love,\n" +
                "smiles, and sweet moments ❤️\n\n" +
                "You are special 💕"
        );
        message.setFont(new Font("Comic Sans MS", Font.PLAIN, 18));
        message.setEditable(false);
        message.setBackground(Color.PINK);
        message.setForeground(Color.DARK_GRAY);

        JButton button = new JButton("Click for Surprise 💝");
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(Color.RED);
        button.setForeground(Color.WHITE);

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame,
                        "💖 You are Loved! 💖\nHappy Valentine's Day!",
                        "Love Message",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        panel.add(title, BorderLayout.NORTH);
        panel.add(message, BorderLayout.CENTER);
        panel.add(button, BorderLayout.SOUTH);

        frame.add(panel);
        frame.setVisible(true);
    }
}
