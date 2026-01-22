import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class helloword extends JFrame {
    
    public helloword() {
        setTitle("Hello World Application");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Create main panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));
        mainPanel.setBackground(new Color(45, 52, 54));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Create header panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(45, 52, 54));
        headerPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
        
        // Create title label
        JLabel titleLabel = new JLabel("Welcome!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(new Color(52, 211, 153));
        headerPanel.add(titleLabel);
        
        // Create center panel
        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(55, 65, 81));
        centerPanel.setLayout(new GridBagLayout());
        centerPanel.setBorder(BorderFactory.createRaisedBevelBorder());
        
        // Create hello world label
        JLabel helloLabel = new JLabel("Hello World");
        helloLabel.setFont(new Font("Arial", Font.BOLD, 48));
        helloLabel.setForeground(new Color(255, 193, 7));
        centerPanel.add(helloLabel);
        
        // Create button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(45, 52, 54));
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        // Create buttons
        JButton clickButton = new JButton("Click Me!");
        clickButton.setFont(new Font("Arial", Font.BOLD, 14));
        clickButton.setBackground(new Color(52, 211, 153));
        clickButton.setForeground(Color.WHITE);
        clickButton.setFocusPainted(false);
        clickButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Arial", Font.BOLD, 14));
        exitButton.setBackground(new Color(239, 68, 68));
        exitButton.setForeground(Color.WHITE);
        exitButton.setFocusPainted(false);
        exitButton.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Add button action listeners
        clickButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Hello World! 🌍", 
                    "Message", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        
        buttonPanel.add(clickButton);
        buttonPanel.add(exitButton);
        
        // Add panels to main panel
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new helloword();
            }
        });
    }
}