package xyz.d2115420.javagame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class EventListener implements KeyListener, ActionListener {
    private SwingWindow window;
    private Board board;

    public EventListener(Board board) {
        this.board = board;
    }

    public EventListener(SwingWindow window) {
        this.window = window;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        window.startButtonClicked();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        board.keyPressed(e);
    }

    @Override
    public void keyTyped(KeyEvent e) {}
    @Override
    public void keyReleased(KeyEvent e) {}
}
