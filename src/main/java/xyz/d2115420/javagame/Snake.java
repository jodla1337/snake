package xyz.d2115420.javagame;

import java.awt.Color;
import java.awt.Point;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.LinkedList;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Snake {
    public LinkedList<Point> body = new LinkedList<Point>();
    public Board board;
    public final JFrame frame;

    private static final Color SNAKE_COLOR = Color.green;
    private final JLabel snakeHead;

    public static final int LEFT = 1;
    public static final int UP = 2;
    public static final int RIGHT = 3;
    public static final int DOWN = 4;
    public int direction;
    
    public Snake(int boardsize, Board board, JFrame frame) {
        this.board = board;
        this.snakeHead = getHeadImage();
        this.frame = frame;

        int half = boardsize/2;
        Point head = new Point(half, half);
        Point tail = new Point(half - 1, half);
        this.direction = RIGHT;

        addHead(head);
        addTail(tail);
    }

    private JLabel getHeadImage() {
        JLabel headImage = new JLabel();
        try {
            BufferedImage image = ImageIO.read(getClass().getResourceAsStream("/flexi-mordka.jpg"));
            headImage.setIcon(new ImageIcon(image.getScaledInstance(board.cell(0,0).getWidth(), board.cell(0,0).getHeight(), 0)));
            headImage.repaint();
        } catch (IOException ex) {}
        return headImage;
    }

    final public void addTail(Point point) {
        body.addFirst(point);
        board.cell(point).setBackground(SNAKE_COLOR);
        frame.revalidate();
    }

    final public void addHead(Point point) {
        body.addLast(point);
        board.cell(point).setBackground(SNAKE_COLOR);
        board.cell(point).add(this.snakeHead);
        frame.revalidate();
    }

    final public void removeTail() {
        Point oldTail = body.getFirst();
        body.removeFirst();
        if (!body.getLast().equals(oldTail)) board.cell(oldTail).setBackground(Board.BOARD_COLOR);
    }

    public void move(int direction) {
        Point head = body.getLast();
        int newx = direction == Snake.RIGHT ? head.x + 1 : direction == Snake.LEFT ? head.x - 1 : head.x;
        int newy = direction == Snake.DOWN ? head.y + 1 : direction == Snake.UP ? head.y - 1 : head.y;
        
        Point newHead = new Point(newx, newy);

        if (body.subList(1,body.size()).contains(newHead) || 
            ((newHead.x >= board.size || newHead.y >= board.size) || 
            (newHead.x < 0 || newHead.y < 0))) {

            board.window.status.setText("You lost, score = " + body.size());
            board.gameRunning = false;
            board.gameEnded = true;
        } else {
            board.cell(head).remove(snakeHead);
            board.frame.repaint();
            addHead(newHead);

            if (newHead.equals(board.fruit)) {
                board.createFruit();
            } else {
                removeTail();
            }
        }
    }
}
