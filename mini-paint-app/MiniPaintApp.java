import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MiniPaintApp extends JFrame implements ActionListener {
    private DrawingPanel drawingPanel;
    private JButton lineButton;
    private JButton rectangleButton;
    private JButton ovalButton;
    private JButton clearButton;

    public MiniPaintApp() {
        setTitle("Mini Paint App");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        drawingPanel = new DrawingPanel();

        lineButton = new JButton("Line");
        rectangleButton = new JButton("Rectangle");
        ovalButton = new JButton("Oval");
        clearButton = new JButton("Clear");

        lineButton.addActionListener(this);
        rectangleButton.addActionListener(this);
        ovalButton.addActionListener(this);
        clearButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());
        buttonPanel.add(lineButton);
        buttonPanel.add(rectangleButton);
        buttonPanel.add(ovalButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.NORTH);
        add(drawingPanel, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent event) {
        Object source = event.getSource();

        if (source == lineButton) {
            drawingPanel.setShapeType("Line");
        } else if (source == rectangleButton) {
            drawingPanel.setShapeType("Rectangle");
        } else if (source == ovalButton) {
            drawingPanel.setShapeType("Oval");
        } else if (source == clearButton) {
            drawingPanel.clearShapes();
        }
    }

    public static void main(String[] args) {
        new MiniPaintApp();
    }

}