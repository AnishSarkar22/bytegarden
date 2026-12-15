// LSP violation: Square has the same methods as Rectangle but breaks its promise.
public class LspRectangle {
    public static void main(String[] args) {
        resize(new Rectangle()); // area: 20 (expected 20)
        resize(new Square());    // area: 25 (expected 20)
    }

    // written for Rectangle: setting the width must not change the height
    static void resize(Rectangle r) {
        r.setHeight(4);
        r.setWidth(5);
        System.out.println("area: " + r.area() + " (expected 20)");
    }
}

class Rectangle {
    protected int width;
    protected int height;

    void setWidth(int width) { this.width = width; }
    void setHeight(int height) { this.height = height; }
    int area() { return width * height; }
}

class Square extends Rectangle {
    @Override
    void setWidth(int width) {
        this.width = width;
        this.height = width; // changes the height too: the parent never allowed that
    }

    @Override
    void setHeight(int height) {
        this.width = height;
        this.height = height;
    }
}
