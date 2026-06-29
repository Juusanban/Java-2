import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

public class DrawingPanel extends JPanel implements MouseListener {
    private ArrayList<ShapeData> shapes;
    private String shapeType;
    private int startX;
    private int startY;

    public DrawingPanel() {
        shapes = new ArrayList<ShapeData>();
        shapeType = "Line";
        setBackground(Color.WHITE);
        addMouseListener(this);
    }

    public void setShapeType(String shapeType) {
        this.shapeType = shapeType;
    }

    public void clearShapes() {
        shapes.clear();
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (ShapeData shape : shapes) {
            if (shape.getType().equals("Line")) {
                g.drawLine(shape.getStartX(), shape.getStartY(), shape.getEndX(), shape.getEndY());
            } else if (shape.getType().equals("Rectangle")) {
                int x = Math.min(shape.getStartX(), shape.getEndX());
                int y = Math.min(shape.getStartY(), shape.getEndY());
                int width = Math.abs(shape.getEndX() - shape.getStartX());
                int height = Math.abs(shape.getEndY() - shape.getStartY());
                g.drawRect(x, y, width, height);
            } else if (shape.getType().equals("Oval")) {
                int x = Math.min(shape.getStartX(), shape.getEndX());
                int y = Math.min(shape.getStartY(), shape.getEndY());
                int width = Math.abs(shape.getEndX() - shape.getStartX());
                int height = Math.abs(shape.getEndY() - shape.getStartY());
                g.drawOval(x, y, width, height);
            }
        }
    }

    public void mousePressed(MouseEvent event) {
        startX = event.getX();
        startY = event.getY();
    }

    public void mouseReleased(MouseEvent event) {
        int endX = event.getX();
        int endY = event.getY();

        ShapeData shape = new ShapeData(shapeType, startX, startY, endX, endY);
        shapes.add(shape);

        repaint();
    }

    public void mouseClicked(MouseEvent event) {
    }

    public void mouseEntered(MouseEvent event) {
    }

    public void mouseExited(MouseEvent event) {
    }

}
class ShapeData {
    private String type;
    private int startX;
    private int startY;
    private int endX;
    private int endY;

    public ShapeData(String type, int startX, int startY, int endX, int endY) {
        this.type = type;
        this.startX = startX;
        this.startY = startY;
        this.endX = endX;
        this.endY = endY;
    }

    public String getType() {
        return type;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public int getEndX() {
        return endX;
    }

    public int getEndY() {
        return endY;
    }

}
