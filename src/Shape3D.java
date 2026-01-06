import java.util.ArrayList;
import java.util.List;

public abstract class Shape3D {
    protected List<Point3D> points = new ArrayList<>();
    protected List<Edge> edges = new ArrayList<>();
    protected List<Face> faces = new ArrayList<>();

    public Shape3D() {
        
    }

    // dönme matematiği
    public void rotate(double angleX, double angleY) {
        for (Point3D p : points) {
            // Y ekseni etrafında dönme
            double t = p.x;
            p.x = p.x * Math.cos(angleY) - p.z * Math.sin(angleY);
            p.z = t * Math.sin(angleY) + p.z * Math.cos(angleY);

            // X ekseni etrafında dönme
            t = p.y;
            p.y = p.y * Math.cos(angleX) - p.z * Math.sin(angleX);
            p.z = t * Math.sin(angleX) + p.z * Math.cos(angleX);
        }
    }

    public List<Point3D> getPoints(){
        return points;}
    public List<Edge> getEdges(){
        return edges;}
    public List<Face> getFaces(){
        return faces;}
}