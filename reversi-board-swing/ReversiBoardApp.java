import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ReversiBoardApp extends JFrame implements ActionListener {
    private BoardPanel boardPanel;
    private JLabel statusLabel;
    private JButton resetButton;

    public ReversiBoardApp() {
        setTitle("Reversi Board Swing");
        setSize(600, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        boardPanel = new BoardPanel();

        statusLabel = new JLabel("Current Turn: Black");
        resetButton = new JButton("Reset");

        resetButton.addActionListener(this);

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout());
        topPanel.add(statusLabel);
        topPanel.add(resetButton);

        add(topPanel, BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);

        boardPanel.setStatusLabel(statusLabel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();

        if (source == resetButton) {
            boardPanel.resetBoard();
        }
    }

    public static void main(String[] args) {
        new ReversiBoardApp();
    }

}