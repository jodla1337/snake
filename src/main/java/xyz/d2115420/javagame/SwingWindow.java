package xyz.d2115420.javagame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class SwingWindow {
    public final JFrame frame;
    public Board board;
    public JLabel status;

    private final JPanel startPanel;
    private final JPanel boxPanel;
    private final JTextField whatSize;
    private final JTextField whatSpeed;
 
    private final int width = 800;
    private final int height = 650;

    public final static Font FONT = new Font("Georgia", Font.PLAIN, 30);
    
    public SwingWindow() {
        this.frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocation(400, 200);

        this.startPanel = new JPanel(new GridLayout(0,1));
        startPanel.setSize(500,500);
        startPanel.setBackground(Color.darkGray);
        startPanel.setBorder(BorderFactory.createEmptyBorder(50,150,50,150));

        this.boxPanel = new JPanel();
        boxPanel.setSize(500, 500);
        boxPanel.setLayout(new BoxLayout(boxPanel, BoxLayout.Y_AXIS));
        boxPanel.setBackground(Color.lightGray);

        JLabel askSize = new JLabel("Board size (min. 2):");
        askSize.setFont(SwingWindow.FONT);
        this.whatSize = new JTextField();
        whatSize.setFont(SwingWindow.FONT);
        JLabel askSpeed = new JLabel("Snake speed (cells/second):");
        askSpeed.setFont(SwingWindow.FONT);
        this.whatSpeed = new JTextField();
        whatSpeed.setFont(SwingWindow.FONT);
        JButton startButton = new JButton("Start the game");
        startButton.setFont(SwingWindow.FONT);
        
        boxPanel.add(askSize);
        boxPanel.add(whatSize);
        boxPanel.add(askSpeed);
        boxPanel.add(whatSpeed);
        boxPanel.add(startButton);
        startPanel.add(boxPanel);

        frame.add(startPanel, BorderLayout.CENTER);
        frame.revalidate();
        frame.setSize(this.width, this.height);
        frame.setVisible(true);
        startButton.addActionListener(new EventListener(this));
    }
    public void createBoard(int size, int speed) {
        frame.remove(this.startPanel);

        this.status = new JLabel("Press Enter to start");
        status.setHorizontalAlignment(SwingConstants.CENTER);
        status.setFont(SwingWindow.FONT);
        status.setSize(this.width, 50);
        status.setBackground(Color.darkGray);
        status.setForeground(Color.white);
        status.setOpaque(true);

        frame.add(status, BorderLayout.NORTH);
        board = new Board(size, speed, this);
        board.initGame();
    }
    public void startButtonClicked() {
        try {
            int size = Integer.parseInt(whatSize.getText());
            double cellsPerSec = Double.parseDouble(whatSpeed.getText());
            int snakeSpeed = (int) (1000/cellsPerSec);
            if (size > 1) createBoard(size, snakeSpeed);
        } catch (NumberFormatException exc) {
        }
    }
}
