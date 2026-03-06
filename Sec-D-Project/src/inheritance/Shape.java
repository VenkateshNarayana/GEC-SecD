package inheritance;

public class Shape {
    private float length;
    private float breadh;
    private float radius;

    Shape(float length, float breadth) {
        this.length = length;
        this.breadh = breadth;
    }

    public float getRadius() {
        return this.radius;
    }

    public float getLength() {
        return this.length;
    }

    public float getBreadth() {
        return this.breadh;
    }

    public final void greetMessage() {
        System.out.printf("\nWelcome to Shape Class!!!!");
    }

    public void area() {
        System.out.printf("\ncannot compute area");
    }

    public void perimeter() {
        System.out.printf("\ncannot compute perimeter");
    }

    public void circumference() {
        System.out.printf("\ncannot compute circumference");
    }
}
