package xyz.d2115420.javagame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Board {

    public final SwingWindow window;
    public final JFrame frame;
    public final JPanel panel;
    public HashMap<Point, JPanel> boardMap;
    public final int size;
    public final int snakeSpeed;
    public Snake snake;

    private boolean movedNow = false;
    public boolean gameRunning = false;
    public boolean gameEnded = false;

    private Thread gameLoop;

    public static final Color BOARD_COLOR = Color.lightGray;
    public static final Color FRUIT_COLOR = Color.red;

    public Board(int size, int snakeSpeed, SwingWindow window) {
        this.window = window;
        this.frame = window.frame;
        this.size = size;
        this.snakeSpeed = snakeSpeed;

        this.panel = new JPanel(new GridLayout(size,size));
        panel.setSize(500,500);
        panel.setBackground(Color.darkGray);
        panel.setBorder(BorderFactory.createEmptyBorder(50,150,50,150));

        this.boardMap = new HashMap<Point, JPanel>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                Point point = new Point(j, i);
                boardMap.put(point, new JPanel());

                cell(point).setBackground(Board.BOARD_COLOR);
                panel.add(cell(point));
            }
        }   

        frame.add(panel, BorderLayout.CENTER);
        frame.revalidate();
    }
    
    public void initGame() {
        snake = new Snake(size, this, frame);
        this.createFruit();
        frame.addKeyListener(new EventListener(this));
        frame.requestFocusInWindow();
    }

    public final JPanel cell(int x, int y) {
        return boardMap.get(new Point(x, y));
    }

    public final JPanel cell(Point point) {
        return boardMap.get(point);
    }

    public Point fruit;

    public final void createFruit() {
        ArrayList<Point> possibleFruits = new ArrayList<>();

        for (int y = 0; y < this.size; y++) {
            for (int x = 0; x < this.size; x++) {
                Point point = new Point(x,y);
                if (!snake.body.contains(point)) {
                    possibleFruits.add(point);
                }
            }
        }

        if (!possibleFruits.isEmpty()) {
            int randIndex = (int) (possibleFruits.size()*Math.random());
            
            this.fruit = possibleFruits.get(randIndex);

            cell(fruit).setBackground(Board.FRUIT_COLOR);
            frame.revalidate();
        } else {
            window.status.setText("You won, score = " + (size*size));
            this.gameRunning = false;
            this.gameEnded = false;
        }
    }

    public void startGame() {
        this.gameRunning = true;
        this.gameLoop = new Thread(() -> {
            int i = 0;
            while (this.gameRunning) {
                window.status.setText("Score = " + snake.body.size());
                System.out.println(i++);
                try {
                    synchronized (this) {
                        this.wait(this.snakeSpeed);
                    }
                    if (!this.movedNow) {
                        snake.move(snake.direction);
                    }
                } catch (InterruptedException e) {
                }
                this.movedNow = false;
            }
        });
        gameLoop.start();
    }

    public synchronized void keyPressed(KeyEvent e) {
        int keycode = e.getKeyCode();
        if (this.gameRunning && (keycode > 36 && keycode < 41)) {
            switch (snake.direction) {
                case Snake.LEFT:
                case Snake.RIGHT:
                    if (keycode == 38) {
                        snake.move(Snake.UP);
                        snake.direction = Snake.UP;
                        this.movedNow = true;
                        this.notify();
                    } else if (keycode == 40) {
                        snake.move(Snake.DOWN);
                        snake.direction = Snake.DOWN;
                        this.movedNow = true;
                        this.notify();
                    }
                    break;
                case Snake.UP:
                case Snake.DOWN:
                    if (keycode == 37) {
                        snake.move(Snake.LEFT);
                        snake.direction = Snake.LEFT;
                        this.movedNow = true;
                        this.notify();
                    } else if (keycode == 39) {
                        snake.move(Snake.RIGHT);
                        snake.direction = Snake.RIGHT;
                        this.movedNow = true;
                        this.notify();
                    }
                    break;
            }
        } else if (!this.gameEnded && !this.gameRunning && keycode == 10) {
            this.startGame();
        }
    }
}
