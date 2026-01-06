import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;

public class MouseHandler extends MouseAdapter {
    private Shape3D shape;
    private JPanel canvas;
    private int lastX, lastY;

    public MouseHandler(Shape3D shape, JPanel canvas) {
        this.shape = shape;
        this.canvas = canvas;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        lastX = e.getX();
        lastY = e.getY();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        
        // Mouse hareket farkını hesapla
        double deltaX = x - lastX;
        double deltaY = y - lastY;

        // Şekli döndür (Hassasiyet için 0.01 ile çarptık)
        shape.rotate(deltaY * 0.01, deltaX * 0.01);

        // Ekranı güncelle
        canvas.repaint();

        lastX = x;
        lastY = y;
    }
}