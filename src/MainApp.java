import javax.swing.*;
import java.awt.*;
import java.util.List; 

public class MainApp extends JPanel {
    private Shape3D myShape;

    public MainApp() {
        this.setBackground(Color.BLACK);
        
        // küp yapmaca
        myShape = new Cube(100); 
        
        MouseHandler controller = new MouseHandler(myShape, this);
        this.addMouseListener(controller);
        this.addMouseMotionListener(controller);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        
        //çizgi pürüz azaltıcı
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;
        double fov = 400; 

        List<Point3D> points = myShape.getPoints();
        List<Edge> edges = myShape.getEdges();
        List<Face> faces = myShape.getFaces();

        for (Face face : faces) {
            // çokgen çizmek için koordinat dizileri oluşturma
            int[] xPoints = new int[face.pointIndices.length];
            int[] yPoints = new int[face.pointIndices.length];

            // yüzü oluşturan noktaları hesapla
            for (int i = 0; i < face.pointIndices.length; i++) {
                int index = face.pointIndices[i];
                Point3D p = points.get(index);

                double scale = fov / (fov + 200 - p.z);
                xPoints[i] = (int) (p.x * scale + centerX);
                yPoints[i] = (int) (p.y * scale + centerY);
            }

            // İçini boya
            g2.setColor(face.color);
            g2.fillPolygon(xPoints, yPoints, face.pointIndices.length);
        }
        g2.setColor(Color.white);
        g2.setStroke(new BasicStroke(4));

        for (Edge edge : edges) {
            Point3D p1 = points.get(edge.p1Index);
            Point3D p2 = points.get(edge.p2Index);

            double scale1 = fov / (fov + 200 - p1.z);
            int x1 = (int) (p1.x * scale1 + centerX);
            int y1 = (int) (p1.y * scale1 + centerY);

            double scale2 = fov / (fov + 200 - p2.z);
            int x2 = (int) (p2.x * scale2 + centerX);
            int y2 = (int) (p2.y * scale2 + centerY);

            g2.drawLine(x1, y1, x2, y2);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Jküp döndürme");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(new MainApp());
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}