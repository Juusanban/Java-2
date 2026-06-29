import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class BoardPanel extends JPanel implements MouseListener {
    private int[][] board;
    private int currentTurn;
    private JLabel statusLabel;

    public BoardPanel() {
        board = new int[8][8];
        currentTurn = 1;
        setBackground(Color.GREEN);
        addMouseListener(this);
    }

    public void setStatusLabel(JLabel statusLabel) {
        this.statusLabel = statusLabel;
        updateStatus();
    }

    public void resetBoard() {
        board = new int[8][8];
        currentTurn = 1;
        updateStatus();
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        int cellSize = Math.min(getWidth(), getHeight()) / 8;

        drawBoard(g, cellSize);
        drawStones(g, cellSize);
    }

    private void drawBoard(Graphics g, int cellSize) {
        g.setColor(new Color(0, 120, 0));
        g.fillRect(0, 0, cellSize * 8, cellSize * 8);

        g.setColor(Color.BLACK);

        for (int i = 0; i <= 8; i++) {
            g.drawLine(i * cellSize, 0, i * cellSize, cellSize * 8);
            g.drawLine(0, i * cellSize, cellSize * 8, i * cellSize);
        }
    }

    private void drawStones(Graphics g, int cellSize) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] == 1) {
                    g.setColor(Color.BLACK);
                    g.fillOval(col * cellSize + 5, row * cellSize + 5, cellSize - 10, cellSize - 10);
                } else if (board[row][col] == 2) {
                    g.setColor(Color.WHITE);
                    g.fillOval(col * cellSize + 5, row * cellSize + 5, cellSize - 10, cellSize - 10);
                    g.setColor(Color.BLACK);
                    g.drawOval(col * cellSize + 5, row * cellSize + 5, cellSize - 10, cellSize - 10);
                }
            }
        }
    }

    public void mouseClicked(MouseEvent event) {
        int cellSize = Math.min(getWidth(), getHeight()) / 8;

        int col = event.getX() / cellSize;
        int row = event.getY() / cellSize;

        if (row < 0 || row >= 8 || col < 0 || col >= 8) {
            return;
        }

        if (board[row][col] != 0) {
            return;
        }

        board[row][col] = currentTurn;

        if (currentTurn == 1) {
            currentTurn = 2;
        } else {
            currentTurn = 1;
        }

        updateStatus();
        repaint();
    }

    private void updateStatus() {
        if (statusLabel == null) {
            return;
        }

        int blackCount = 0;
        int whiteCount = 0;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (board[row][col] == 1) {
                    blackCount++;
                } else if (board[row][col] == 2) {
                    whiteCount++;
                }
            }
        }

        String turnText;

        if (currentTurn == 1) {
            turnText = "Black";
        } else {
            turnText = "White";
        }

        statusLabel.setText("Current Turn: " + turnText + " / Black: " + blackCount + " / White: " + whiteCount);
    }

    public void mousePressed(MouseEvent event) {
    }

    public void mouseReleased(MouseEvent event) {
    }

    public void mouseEntered(MouseEvent event) {
    }

    public void mouseExited(MouseEvent event) {
    }

}