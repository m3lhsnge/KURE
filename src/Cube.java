import java.awt.Color;
public class Cube extends Shape3D {
    
    public Cube(double size) {
        super();
        points.add(new Point3D(-size, -size, -size)); // 0
        points.add(new Point3D(size, -size, -size));  // 1
        points.add(new Point3D(size, size, -size));   // 2
        points.add(new Point3D(-size, size, -size));  // 3
        
        points.add(new Point3D(-size, -size, size));  // 4
        points.add(new Point3D(size, -size, size));   // 5
        points.add(new Point3D(size, size, size));    // 6
        points.add(new Point3D(-size, size, size));   // 7

        edges.add(new Edge(0, 1)); 
        edges.add(new Edge(1, 2));
        edges.add(new Edge(2, 3));
        edges.add(new Edge(3, 0));
        // Ön Yüz
        edges.add(new Edge(4, 5));
        edges.add(new Edge(5, 6));
        edges.add(new Edge(6, 7));
        edges.add(new Edge(7, 4));
        // Bağlantı Direkleri
        edges.add(new Edge(0, 4));
        edges.add(new Edge(1, 5));
        edges.add(new Edge(2, 6));
        edges.add(new Edge(3, 7));

        Color faceColor = new Color(0,255,255,200);
        faces.add(new Face(new int[]{4, 5, 6, 7}, faceColor)); // Ön Yüz
        faces.add(new Face(new int[]{0, 1, 2, 3}, faceColor)); // Arka Yüz
    }
}