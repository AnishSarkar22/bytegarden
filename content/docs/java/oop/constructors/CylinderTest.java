// program to calculate the volume and surface area of a cylinder using non parameterized as well as parameterized constructor
class Cylinder {
    private int radius;
    private int height;

    public Cylinder() {
        radius = height = 1;
    }

    public Cylinder(int r, int h) {
        this.radius = r;
        this.height = h;
    }

    public int getHeight() {
        return height;
    }

    public int getRadius() {
        return radius;
    }

    public void setHeight(int h) {
        if (h >= 0)
            height = h;
        else
            height = 0;
    }

    public void setRadius(int r) {
        if (r >= 0)
            radius = r;
        else
            radius = 0;
    }

    public void setDimensions(int h, int r) {
        height = h;
        radius = r;
    }

    public double lidArea() {
        return Math.PI * radius * radius;
    }

    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    public double drumArea() {
        return 2 * lidArea() + perimeter() * height;
    }

    public double volume() {
        return lidArea() * height;
    }
}

public class CylinderTest {

    public static void main(String[] args) {
        Cylinder c = new Cylinder();  // no-argument constructor: radius = 1, height = 1
        c.setHeight(10);              // height = 10
        c.setRadius(7);               // radius = 7
        c.setDimensions(10, 7);       // (height, radius): overwrites both, so the last values set win

        System.out.println("LidArea " + c.lidArea());
        System.out.println("Circumference " + c.perimeter());
        System.out.println("totalSurfaceArea " + c.drumArea());
        System.out.println("Volume " + c.volume());
        System.out.println("Height" + c.getHeight());
        System.out.println("Radius" + c.getRadius());

    }
}